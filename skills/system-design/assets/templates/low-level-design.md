# Low-Level Design (LLD): [Component or implementation scope]

**Status:** [Draft / Approved] | **Owner:** [Name] | **Updated:** [YYYY-MM-DD]
**HLD:** [Link or reference] | **Requirements:** [PRD IDs covered]

> Detail only the selected implementation scope; do not repeat the HLD.
> Use the project's paradigm. Classes and method signatures are not mandatory.
> Label assumptions and TBDs; mark inapplicable concerns as N/A with a reason.

## 1. Scope and structure
- **Behavior covered:** [What this implementation delivers and excludes.]
- **Internal structure:** [Modules or equivalent units, responsibilities, and dependency direction.]

## 2. Contracts
| Interface / operation | Input and validation | Output | Errors / failure behavior |
|---|---|---|---|
| [API, event, job, or internal interface] | [Required fields and constraints] | [Result or payload] | [Failure and caller response] |

- **Contract details:** [Auth, versioning, and compatibility where relevant. Link schemas or add a minimal example only when needed.]

## 3. Data and invariants
- **Data structures:** [Entities, fields, types, keys, relationships, and relevant indexes.]
- **Invariants:** [Rules that must always hold and where they are enforced.]
- **Persistence:** [Transaction boundaries, access patterns, and migration requirements.]

## 4. Processing and failure handling
- **Critical sequence:** [Short numbered flow or a small sequence diagram, including failure paths.]
- **State changes:** [Allowed transitions and their conditions, if applicable.]
- **Retries and idempotency:** [Retry conditions, limits, deduplication key, and duplicate handling.]
- **Concurrency:** [Ordering, race conditions, and conflict handling where applicable.]
- **Diagnostics:** [Logs, metrics, and tracing needed to investigate failures; exclude sensitive data.]

## 5. Verification and open points
| Scenario | Test level | Expected result |
|---|---|---|
| [Requirement, invariant, or failure path] | [Unit / Integration / E2E] | [Observable assertion] |

- **Coverage:** [Include relevant happy paths, invalid inputs, failures, duplicate requests, and concurrent operations.]
- **Open decisions and risks:** [Unresolved issue, impact, and owner or next step.]
