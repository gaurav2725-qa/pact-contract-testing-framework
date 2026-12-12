# Pact Contract Testing Framework

A local Pact consumer/provider example. The consumer test uses a Pact mock
server to generate a contract, then verifies that a local provider satisfies
that contract. No Pact Broker or external service is required.

## Description and workflow

**Description:** A local Pact consumer/provider example that generates a contract from a consumer test and
verifies it against a local provider.

**Workflow:**
1. The consumer test uses a Pact mock server to exercise the consumer interaction and write
   the contract.
2. The provider verification checks that the local provider satisfies the generated
   contract.
3. No Pact Broker or external service is needed for this example.

**Run and validate:** Install dependencies with `npm ci`, then run
   `npm test`.

## Run locally

Requires Node.js 22 or newer.

```sh
npm ci
npm test
```

The consumer contract is written to `pacts/TodoConsumer-TodoProvider.json`.
The test regenerates this sample contract before provider verification.
