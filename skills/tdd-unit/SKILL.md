---
name: tdd-unit
description: Implement technology-agnostic unit tests with TDD.
disable-model-invocation: false
---

# Implement Unit Tests

Implement fast and isolated unit tests using the language, test framework, mocking library, and conventions already adopted by the current project.

This skill defines testing fundamentals, not Java-specific rules. The Java files included with this skill are illustrative examples of test structure and dependency boundaries. Translate those concepts to the project's stack instead of copying Java, JUnit, or Mockito by default.

## Unit Test Boundary

A unit test must execute a small unit of behavior entirely in memory.

- Do not start, load, or bootstrap the application context.
- Do not start the dependency injection container, web server, worker host, framework runtime, or complete application module graph.
- Do not use annotations, fixtures, or base classes that boot the application merely to test one class or function.
- Instantiate the subject under test and its in-process collaborators directly whenever the stack allows it.
- Do not connect to real databases, brokers, APIs, filesystems, cloud services, or other external infrastructure.
- Do not use TestContainers, embedded infrastructure, or application-wide test harnesses in unit tests.

A test that requires the application context or real infrastructure belongs in an integration, component, contract, or end-to-end test suite.

## Technology Independence

Apply these rules to any programming language or framework.

1. Detect the project's existing test framework and conventions.
2. Use the project's native assertion and test-double tools.
3. Preserve the project's naming, directory, fixture, and test-discovery conventions.
4. Express dependencies using the stack's equivalent of interfaces, protocols, ports, functions, callbacks, or injected objects.
5. Do not introduce Java, JUnit, Mockito, or object-oriented patterns into a stack that uses different testing idioms.

## TDD Workflow

Develop one behavior at a time using RED-GREEN-REFACTOR:

1. **RED:** write the smallest test that describes the next expected behavior before writing its production implementation.
2. Run the test and confirm it fails for the expected reason, not because of a syntax, configuration, or setup error.
3. **GREEN:** write only the minimum production code required to make that test pass.
4. Run the focused test and then the relevant test suite to confirm the behavior passes without regressions.
5. **REFACTOR:** improve names, structure, and duplication while keeping all tests green.

Do not present tests written after the implementation as TDD. If production code already exists, first create a failing characterization or regression test for behavior that is missing or incorrect.

## Test Structure

Organize each test using Arrange, Act, Assert:

1. **Arrange:** create test data, the subject under test, and required collaborators.
2. **Act:** execute one observable behavior.
3. **Assert:** verify the returned result, resulting state, or required interaction.

Keep one behavior per test and give the test a name that describes the expected outcome.

## Sociable Unit Tests

Prefer sociable unit tests when collaborators are fast, deterministic, in-process, and free of external side effects. Exercise the subject together with those real collaborators instead of mocking every internal class or function.

The Java example at [`sociable-unit-test/CalculadoraPedidoTest.java`](sociable-unit-test/CalculadoraPedidoTest.java) demonstrates the structure only. Apply the same boundary and Arrange-Act-Assert flow using the current project's language and tools.

## Dependencies That Cross External Boundaries

When the subject communicates with an external system:

1. Represent the boundary with the stack's appropriate abstraction, such as an interface, protocol, port, function, or injected client.
2. Inject that dependency into the subject under test.
3. Replace it with a mock, stub, spy, or fake provided by the project's test stack.
4. Verify the observable result or required interaction without connecting to the external system.
5. Avoid mocking internal implementation details that do not cross a boundary.

The Java example at [`external-dependency-unit-test/OrderServiceTest.java`](external-dependency-unit-test/OrderServiceTest.java) illustrates a mocked message-broker boundary. It is not a requirement to use Java, interfaces, JUnit, or Mockito in other stacks.

## About the Java Examples

The single-file examples colocate tests and simplified production types only to keep each concept readable in one file. In a real project, production code must remain in the production source set and the unit test must import and exercise that code rather than redefining it inside the test.

## Verification

Before completing a unit test, confirm that:

- the application context was not started;
- no external infrastructure was started or contacted;
- the test runs entirely in memory;
- real collaborators are used when they are fast and deterministic;
- external boundaries are replaced with appropriate test doubles;
- the test follows the current project's stack and conventions;
- the test verifies behavior rather than internal implementation details;
- the test is deterministic and can run independently.
