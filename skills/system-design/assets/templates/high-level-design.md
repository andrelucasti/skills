# High-Level Design (HLD): [Project name]

**Status:** [Draft / Approved] | **Owner:** [Name] | **Updated:** [YYYY-MM-DD]
**PRD:** [Link or reference]

> Keep this at system level; reference the PRD instead of repeating it.
> Label proposals, assumptions, and TBDs. Use N/A with a reason where appropriate.

## 1. Scope and drivers
- **Design scope:** [System boundary, external actors, and exclusions.]
- **Key requirements:** [PRD IDs and constraints that shape the architecture.]
- **Scale assumptions:** [Expected load, data volume, and growth; distinguish estimates from facts.]

## 2. Architecture and critical flows
- **Approach:** [Architecture style and why it fits the drivers.]
- **Diagram:** [One small Mermaid diagram showing boundaries, components, stores, and external systems.]

| Component | Responsibility | Interfaces / dependencies |
|---|---|---|
| [Name] | [What it owns] | [What it exposes or consumes] |

- **Critical flows:** [Main end-to-end paths, sync/async interactions, and protocols.]

## 3. Data strategy
- **Ownership and storage:** [Data owners, store choices, and rationale.]
- **Consistency:** [Consistency requirements and transaction boundaries.]
- **Lifecycle:** [Retention, deletion, backup, and migration approach.]

## 4. Quality and operation
| Attribute | Target / constraint | Architectural response |
|---|---|---|
| [Relevant quality attribute] | [Requirement ID and measurable target, or TBD] | [Design choice that addresses it] |

- **Reliability and scale:** [Failure handling, recovery objectives, and capacity strategy.]
- **Security and privacy:** [Trust boundaries, access control, and sensitive data protection.]
- **Deployment:** [Hosting, provisioning, rollout, and rollback approach.]
- **Observability:** [Critical signals, alerts, and operational ownership.]

## 5. Decisions and open points
| Decision / status | Alternatives considered | Rationale and trade-offs |
|---|---|---|
| [Proposed / Accepted choice] | [Viable alternatives] | [Benefits, costs, and accepted risks] |

- **Open risks and assumptions:** [Impact, validation needed, and owner or next step.]
