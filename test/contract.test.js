const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const test = require('node:test');
const { Pact, SpecificationVersion, Verifier } = require('@pact-foundation/pact');
const { createProviderServer } = require('../src/provider');
const { getTodo } = require('../src/todo-client');

const pactDirectory = path.resolve(__dirname, '../pacts');
const pactFile = path.join(pactDirectory, 'TodoConsumer-TodoProvider.json');
const expectedTodo = {
  id: '7',
  title: 'Review API contract',
  completed: false,
};

test('consumer interaction generates a contract and provider satisfies it', async () => {
  fs.mkdirSync(pactDirectory, { recursive: true });
  fs.rmSync(pactFile, { force: true });

  const consumerPact = new Pact({
    consumer: 'TodoConsumer',
    provider: 'TodoProvider',
    dir: pactDirectory,
    spec: SpecificationVersion.SPECIFICATION_VERSION_V4,
    logLevel: 'error',
  });

  await consumerPact
    .addInteraction()
    .given('todo 7 exists')
    .uponReceiving('a request for todo 7')
    .withRequest('GET', '/todos/7', (builder) => {
      builder.headers({ Accept: 'application/json' });
    })
    .willRespondWith(200, (builder) => {
      builder.jsonBody(expectedTodo);
    })
    .executeTest(async (mockServer) => {
      const todo = await getTodo(mockServer.url, '7');
      assert.deepEqual(todo, expectedTodo);
    });

  assert.ok(fs.existsSync(pactFile), 'consumer test should write a Pact contract');

  const providerServer = createProviderServer();
  await new Promise((resolve, reject) => {
    providerServer.once('error', reject);
    providerServer.listen(0, '127.0.0.1', resolve);
  });

  try {
    const address = providerServer.address();
    const verifier = new Verifier({
      provider: 'TodoProvider',
      providerBaseUrl: `http://127.0.0.1:${address.port}`,
      pactUrls: [pactFile],
      stateHandlers: { 'todo 7 exists': async () => {} },
      logLevel: 'error',
    });
    await verifier.verifyProvider();
  } finally {
    await new Promise((resolve, reject) => {
      providerServer.close((error) => error ? reject(error) : resolve());
    });
  }
});
