# Pact Contract Testing Framework

A local Pact consumer/provider example. The consumer test uses a Pact mock
server to generate a contract, then verifies that a local provider satisfies
that contract. No Pact Broker or external service is required.

## Run locally

Requires Node.js 22 or newer.

```sh
npm ci
npm test
```

The consumer contract is written to `pacts/TodoConsumer-TodoProvider.json`.
The test regenerates this sample contract before provider verification.
