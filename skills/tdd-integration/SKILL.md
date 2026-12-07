---
name: tdd-integration
description: Implement technology-agnostic integration tests with TDD.
disable-model-invocation: false
---

# Implement Integration Tests

Implement integration tests that verify collaboration between multiple application components, adapters, and infrastructure boundaries using the language, framework, and conventions already adopted by the current project.

This skill defines testing fundamentals, not Java-specific rules. The Java files included with this skill provide structural examples only. Translate the same boundaries and test flow to the project's stack instead of copying Java, JUnit, or Mockito by default.

## Integration Test Boundary

Define the integration boundary before writing the test. Components inside that boundary should use real implementations. Replace only dependencies that are external to the selected boundary.

Integration tests should bootstrap the relevant application context when framework wiring is part of the behavior under test. Otherwise, manually compose the selected real component graph using the stack's standard integration-test mechanism. Load only the context required by the scenario rather than the complete application.

An integration test may cover combinations such as:

- controller, service, and repository;
- service, repository, and database;
- producer, serializer, and event-broker adapter;
- application module and an in-memory infrastructure implementation;
- framework wiring and a controlled infrastructure dependency.

## Do Not Test Framework Behavior

Test application-owned behavior and collaboration, not code generated or fully implemented by a framework.

For example, directly testing that a framework repository's inherited `save` or `findById` method works adds little project value. Prefer a scenario that passes through application-owned code, persists data through the repository, and verifies the resulting state or behavior.

## Technology Independence

Apply these rules to any programming language or framework.

1. Detect the project's existing integration-test framework and conventions.
2. Use the project's native assertions, fixtures, test doubles, containers, and lifecycle tools.
3. Preserve the project's naming, directory, setup, teardown, and test-discovery conventions.
4. Use the stack's equivalent of repositories, ports, protocols, adapters, queues, functions, or injected clients.
5. Do not introduce Java, JUnit, Mockito, Spring, or object-oriented patterns into a stack that uses different testing idioms.

## TDD Workflow

Develop one integration behavior at a time using RED-GREEN-REFACTOR:

1. **RED:** define the smallest integration boundary and write a test for one collaboration or infrastructure behavior before implementing it.
2. Run the test and confirm it fails for the expected missing behavior, mapping, wiring, persistence, or publication result.
3. **GREEN:** implement only the minimum production behavior and integration wiring required to make the test pass.
4. Run the focused integration test and then the relevant test suites to detect regressions.
5. **REFACTOR:** improve the production components, adapters, fixtures, and test setup while keeping all tests green.

Build vertical slices rather than writing every integration test first and implementing the complete feature afterward. Tests written only after the production integration exists are not TDD.

## Test Structure

Organize each test using Arrange, Act, Assert:

1. **Arrange:** bootstrap the relevant context and configure the real components and controlled dependencies.
2. **Act:** execute behavior that crosses the selected integration boundary.
3. **Assert:** verify persisted state, emitted events, serialized requests, returned results, or required boundary interactions.

## Infrastructure Strategy

Use real infrastructure when its behavior is part of the integration being tested. Prefer the project's existing TestContainers, local containers, `compose.yaml`, embedded services, or managed test environment.

When the project does not provide the infrastructure connection, or when the real dependency is outside the intended boundary, use an intentional substitute:

- a **fake** with a working but simplified implementation;
- an **in-memory database or collection**;
- an **in-memory queue or event broker**;
- a **mock** for an external third-party or cloud API.

## Fake Objects

Use a fake when the test needs a working implementation with simplified in-memory behavior. A fake implements the production contract but takes shortcuts that make it unsuitable for production.

The example at [`fake-memory-database/MemoryDatabaseIntegrationTest.java`](fake-memory-database/MemoryDatabaseIntegrationTest.java) integrates a service, repository, and memory database implemented with an array. The array is an illustrative implementation detail, not a requirement for other stacks.

## In-Memory Event Broker

Use an in-memory broker when the integration boundary includes event publication or consumption but does not require the behavior of a real broker product.

The example at [`memory-event-broker/MemoryEventBrokerIntegrationTest.java`](memory-event-broker/MemoryEventBrokerIntegrationTest.java) integrates an order service with a memory broker backed by Java's `ArrayBlockingQueue`. Other stacks should use an equivalent in-memory FIFO queue.

## Mocked External APIs

Third-party and cloud APIs such as payment providers, maps services, email providers, or AWS APIs should not be contacted directly by the integration test unless the test suite explicitly targets a sandbox or contract environment.

Keep application-owned components real and mock only the external client boundary. Verify the request mapping, serialization, configuration, or invocation sent through that boundary.

The example at [`mock-sqs-api/SqsApiIntegrationTest.java`](mock-sqs-api/SqsApiIntegrationTest.java) integrates an order service with an SQS publisher adapter while mocking the external SQS API client. It demonstrates the boundary and interaction structure only; it does not require AWS, Java, JUnit, or Mockito in other stacks.

## About the Java Examples

The single-file Java examples intentionally colocate the test and simplified production types so each concept can be read in one place. In a real project, production components must live in the production source set and the tests must import and exercise those components. The examples also omit framework-specific context bootstrapping; use the test context, module fixture, dependency graph, or lifecycle mechanism appropriate to the actual integration boundary.

## Verification

Before completing an integration test, confirm that:

- the integration boundary is explicitly identifiable;
- the relevant application context or component graph is bootstrapped;
- application-owned components inside the boundary use real implementations;
- framework-generated behavior is not the sole subject of the test;
- infrastructure uses an intentional real, containerized, fake, in-memory, or mocked strategy;
- third-party APIs are mocked unless a sandbox or contract environment is explicitly required;
- the test verifies collaboration or boundary behavior rather than a single isolated method;
- external state is reset or isolated between tests;
- the test is deterministic and can run independently;
- the implementation follows the current project's language and conventions.
