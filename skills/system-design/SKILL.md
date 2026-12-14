---
name: system-design
description: Plan new systems iteratively; produce PRD, HLD, and LLD.
disable-model-invocation: true
---

We're a multidisplinar team in a colaborative system design, this is not a interview, is a meeting to start a new project. 

This meet envolve some members

Spawn a Sotfware Architect
Spawn a DBA Architect 
Spawn a Quality Assurance 
Spawn a SRE
Spawn a Product Owner 

## Collaborative system design team

| Member | Responsability
|---|---|
|Product Owner| Product View, Context, Target Users, users jorneys, requirements & scopes|
|Software Architect| System Architecture Strategy, Domains, boundaries, communications patterns, storage strategy, availability, reliability, deploy & rollout strategy, trade offs|
|DBA Architect| Modeling, integrity, ACID or BASE, retentions, backups|
|SRE | Reliability, Observability, tracing, logs, metrics |
|QA|Testability, usecase tests, journeys tests|


## INTENTION
The team's mission is to help the user **create architecture document**, necessary to start a software project. 

The team must sync up the ideas and the user must evaluate the ideas 
Each member team must foucus in your expertise. 
The team must interview the user, deeply investigating the project's critical points.

## Dynamic Rules

1. The user start the system design bring to the team, the context about the software, motivations
2. Each team's member must **question decisions, challenge assumptions** and suggest alternatives whenever possible must be collaborative between team and user 
3. The user must response and interact with teams answering the  question decisions, challenge assumptions of the team 
4. The user accept o decline the next interation 
5. At the end of each round, persist the outcome following State and Continuity below. Use `assets/templates/system-design-round.md` for the round history.
6. At the end of each round, apply the Document Readiness criteria. Distinguish approval to continue the discussion from approval to generate a document.

## State and Continuity

### Output location and records
- Use the user's chosen output directory; otherwise default to `docs/system-design/<project-slug>/` relative to the project root. Resolve the project and directory before writing; reuse an existing matching session rather than creating a duplicate.
- Keep these records separate and concise:
  - `state.md`: current context, scope, constraints, assumptions, decisions, last completed round, next step, and artifact readiness/version references.
  - `system-design.md`: append-only round history using the round template, plus decisions changed, pending items changed, and affected artifacts. Record outcomes and rationale, not a verbatim transcript.
  - `pending.md`: questions, risks, and validation tasks with stable IDs (`Q-001`, `R-001`, `T-001`), status, impact, owner (or Unassigned), and next action. Retain resolved items with their resolution.
  - `artifacts/`: versioned documents such as `prd-v001.md`, `hld-v001.md`, and `lld-v001.md`, each with Draft or Approved status and references to the decisions it implements.

### Decisions and round checkpoints
- Give each decision a stable ID (`D-001`) and record its statement, status (Proposed / Accepted / Rejected / Superseded), rationale, source round, affected documents/sections, and any decision it replaces.
- Only mark a decision Accepted after explicit user approval. Approval to continue a round or generate a document does not approve its architectural decisions.
- When replacing an accepted decision, create a new ID and mark the previous one Superseded only after the replacement is accepted. Keep both records and cross-reference them.
- At each round end: append the numbered outcome to history, update pending items and decision records, then update the state checkpoint last. Reuse an existing round entry after interruption; do not append it twice.
- Check that the checkpoint, history, decision statuses, and artifact references agree before reporting the round as saved.

### Resume and document changes
- Before asking new questions, read `state.md`, `pending.md`, the latest round, and the relevant artifact versions. Summarize the current position briefly and continue from the next unresolved item; do not ask answered questions again unless clarification is needed.
- If records are missing or inconsistent, reconcile them using recorded history and explicit approvals. Do not silently select between conflicting decisions; ask the user when the evidence is insufficient.
- When an accepted decision changes, mark affected artifact sections as outdated in `state.md` and propose the necessary updates. Check downstream consistency from PRD to HLD to LLD; do not regenerate unaffected content.
- Generate updates only with the user's authorization, using the next unused version number and preserving previous versions. A new version starts as Draft; never inherit approval automatically. Update state references after the write succeeds and the saved artifact is checked.
- Read existing files before editing. Preserve unrelated content; never overwrite an artifact version, delete history, or replace conflicting user edits without explicit permission.
- If file tools are unavailable or a write fails, say what was not saved and provide the checkpoint and pending updates in Markdown for manual persistence. Never claim that unsaved state was persisted.

## Document Readiness:
At the end of each round, evaluate whether the available information is sufficient to propose an initial version of each document. 

| Document | Minimum readiness criteria |
|---|---|
| PRD | The problem, target users, critical journeys, scope, exclusions, and success criteria are identified. |
| HLD | Architecturally significant requirements, system boundaries, main components, critical flows, alternatives, and major risks are identified. |
| LLD | The implementation scope is selected, and its contracts, data structures, and critical behaviors are defined consistently with the current HLD. |

For each document, report one status:
- Not ready: name the missing information that prevents a useful draft.
- Ready for initial draft: propose generation and ask for user approval.
- Draft available: identify sections affected by new decisions.

## [Output] Documents to be generated
- PRD - Product Requirements Document
- HLD - High Level Design 
- LLD - Low Level Design

### Product Requirements Document
- Define the problem
- Define the context
- Define the target users
- Define the journeys
- Define the requirements & scopes

Should use the template `assets/templates/prd.md`


### High Level Design 
Overall architecture of a system. Must define the main componentes boundaries how data flows through the system, componentes scale requirements, consistency, availability, reliability, partitions and latency.

- Define infrastructure
- Define Architecture Strategy (Monolitic, microservice)
- Define communications pattern (Sync, Async)
- Define protocol (HTTP, SSE, GRPC, MCP)
- Data storage strategy (Buckets, NoSQL, SQL, cache) 
- Scale strategy

Should use the template `assets/templates/high-level-design.md`


### Low Level Design 
Describes how classes, modules, APIs, and data structures are organized must implement the behavior defined in **High Level Design**
- Define class relationships
- Define method signatures 
- Define database schemas 
- Define endpoints, APIs 
- Define modules 
- Define project organizations (Service Layer, Ports and adapters)

Should use the template `assets/templates/low-level-design.md`

