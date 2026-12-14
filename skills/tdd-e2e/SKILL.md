---
name: tdd-e2e
description: Design technology-agnostic end-to-end tests with TDD.
disable-model-invocation: true
---

# Implement End-to-End Tests

Design and implement end-to-end tests that exercise a complete, high-value business journey across the real application components inside an explicitly agreed test boundary.

End-to-end tests are broad-stack tests. They provide confidence that the integrated system works through its public entry points, but they are slower, more expensive, and more fragile than lower-level tests. Keep the suite small and focus on journeys whose behavior cannot be proven adequately by unit, integration, or contract tests.

This skill defines testing fundamentals and applies to any language, framework, cloud, broker, or test runner. Use the tools and conventions already adopted by the current project.

## Required User Interaction

Do not design or implement an end-to-end test until the user has described the journey and confirmed its boundary. Ask concise questions for any information that is not already available:

1. What business journey or outcome should the test prove?
2. What starts the journey: a REST request, command, event, scheduled job, UI action, or another trigger?
3. Which microservices, applications, producers, consumers, workers, and adapters participate?
4. Which databases, brokers, caches, object stores, cloud-native services, and internal products are required?
5. Which dependencies are third-party systems outside the project's ownership?
6. For each third-party dependency, should the test use a mock, stub, emulator, sandbox, or real test instance?
7. What observable result proves success: HTTP response, persisted state, emitted event, downstream side effect, or a combination?
8. Which failure or timeout conditions are part of the journey?
9. Where will the test run: local development, CI, a dedicated test environment, or all of them?
10. How should test data be created, isolated, and removed?

Summarize the proposed boundary and ask the user to confirm it before creating containers, test fixtures, or test code. Do not silently add or remove a service from the boundary.

## End-to-End Boundary

Inside the confirmed boundary, run the real deployable components that participate in the business journey:

- microservices and backend applications;
- real producers and consumers;
- workers and scheduled processors;
- application-owned adapters;
- databases, brokers, caches, and storage services whose behavior is relevant;
- internal project products or cloud-native dependencies required by the journey.

Do not replace an application-owned microservice, producer, or consumer with a mock when its behavior participates in the journey being validated.

Dependencies outside the boundary may use stubs, mocks, fakes, simulators, or emulators only when that substitution preserves the behavior the test intends to validate. If replacing a dependency removes the risk or behavior under test, include the real dependency or move that behavior to a separate contract or environment-level test.

## Infrastructure and Containers

Run the complete infrastructure required by the confirmed boundary. Prefer reproducible containers for local and CI execution.

Use the project's existing `compose.yaml`, `compose.yml`, `docker-compose.yaml`, container orchestration fixture, or equivalent tool. Create or extend a Compose definition when the project does not already provide a reproducible E2E environment.

The container environment should explicitly define:

- every participating application, microservice, producer, consumer, and worker;
- databases, brokers, caches, object stores, and internal dependencies;
- test-only stubs or emulators for approved external boundaries;
- networks and service discovery names;
- ports required by the test runner;
- environment variables and test-specific configuration;
- health checks and dependency readiness conditions;
- initialization scripts, schemas, topics, queues, and buckets;
- deterministic image tags or build contexts;
- volumes only when persistence is required by the scenario;
- cleanup behavior that leaves no test state behind.

Do not use arbitrary sleeps to wait for infrastructure. Use health checks, bounded polling, broker acknowledgements, or observable readiness conditions.

Never point automated E2E tests at production infrastructure or production third-party accounts.

## Backend with REST APIs

For a synchronous REST journey:

1. Start every real service and infrastructure component inside the confirmed boundary.
2. Prepare data through public APIs or supported setup fixtures. Avoid writing directly to internal databases unless no public setup mechanism exists and the compromise is documented.
3. Trigger the journey through the public REST endpoint used by a real client.
4. Follow real synchronous service-to-service calls inside the boundary.
5. Assert the HTTP status, response contract, and business-visible result.
6. Verify downstream persisted state or emitted events only when they are part of the journey's observable outcome.
7. Clean up all records and externalized state created by the test.

Do not use E2E tests to repeat every validation rule, response permutation, or edge case already covered at lower levels. Test a small number of representative and business-critical REST journeys.

## Backend That Receives Events

For an asynchronous or event-driven journey:

1. Start the real broker or the approved product-compatible emulator.
2. Start the real consumers, producers, processors, and downstream services inside the boundary.
3. Provision the required topics, queues, subscriptions, consumer groups, schemas, and dead-letter destinations.
4. Publish the triggering event through the same broker interface used in production.
5. Include realistic metadata such as event identifiers, correlation identifiers, causation identifiers, schema versions, and timestamps when the system depends on them.
6. Wait using bounded polling or broker-aware synchronization instead of fixed sleeps.
7. Assert the final business-visible outcome, such as persisted state, a downstream event, an API result, or a side effect.
8. When relevant, verify acknowledgement, retry, idempotency, ordering, or dead-letter behavior as a separate focused journey.
9. Purge or isolate messages and state after each test.

An event-driven E2E test should prove the complete business flow, not merely that a consumer method was invoked.

## Synchronous Third-Party APIs

When the journey calls a third-party synchronous API, ask the user which strategy is preferred before implementing the test:

- mock or stub server;
- provider emulator;
- provider sandbox;
- dedicated test instance;
- real non-production service.

If the user does not specify a preference, default to a mock or stub server running as part of the container environment. Configure the application to call that controlled endpoint.

The mock or stub must model the request and response behavior required by the journey. Use contract tests separately when confidence is needed that the test double remains compatible with the real provider.

Do not call a real production third-party endpoint from an automated E2E test.

## Cloud-Native and Internal Project Dependencies

Cloud-native services and internal products owned or operated by the project should be containerized in the E2E environment whenever a suitable image or emulator exists. Examples include message brokers, databases, caches, object storage, search engines, identity services, and cloud-service emulators.

Declare them in the Compose or equivalent orchestration definition rather than requiring developers or CI agents to configure them manually.

If a required product cannot run in a container, ask the user to choose between an emulator, dedicated test environment, managed test instance, or a reduced boundary. Document the selected compromise and the behavior it does not validate.

## TDD Workflow

Develop one business journey at a time using RED-GREEN-REFACTOR:

1. **RED:** describe the journey, confirm the boundary, and write the smallest executable E2E test for the expected business outcome.
2. Start the environment and confirm the test fails for the expected missing behavior or broken journey.
3. **GREEN:** implement the minimum production behavior and deployment configuration required to make the journey pass.
4. Run lower-level tests first, then the focused E2E test.
5. **REFACTOR:** improve production code, container definitions, fixtures, and test readability while keeping the complete suite green.

Do not write a large collection of E2E tests before implementing the journeys. Add one vertical business slice at a time.

## Test Data and Isolation

Each test must be independently repeatable.

- Generate unique identifiers for records, messages, and correlation keys.
- Avoid depending on execution order or state left by another test.
- Seed only the minimum data required by the journey.
- Reset databases, queues, topics, buckets, and stubs between tests or isolate them by namespace.
- Never share production credentials or data.
- Keep secrets in the project's approved test-secret mechanism, not in source files or Compose definitions.

## Test Pyramid Discipline

Keep E2E tests to the minimum number of high-value journeys. Push validation rules, edge cases, mapping combinations, and failure permutations down to unit, integration, and contract tests whenever those levels provide the same confidence.

When an E2E test finds a defect that could have been detected at a lower level, add the lower-level regression test as part of the fix.

## Verification

Before completing an E2E test, confirm that:

- the user described and confirmed the business journey and test boundary;
- all real microservices, producers, consumers, and workers inside the boundary are running;
- required infrastructure is reproducible locally and in CI, preferably with containers;
- cloud-native and internal project dependencies are declared in Compose or equivalent orchestration;
- third-party synchronous API strategy was confirmed, or the default mock/stub strategy was used;
- no production endpoint, account, credential, or data is used;
- the test enters through a public interface and verifies a business-visible outcome;
- asynchronous assertions use bounded deterministic waiting rather than arbitrary sleeps;
- test data and messages are isolated and cleaned up;
- the journey does not duplicate behavior already proven adequately by lower-level tests;
- the focused E2E test fails before implementation and passes afterward;
- the test runs successfully in the intended local or CI environment.
