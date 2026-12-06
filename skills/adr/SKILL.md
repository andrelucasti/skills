---
name: adr
description: This is skill is to generate a Architecture Decision Record.
disable-model-invocation: true
---

## Objective
Help the user **document architectural decisions** — already made or still in planning — following the **ADR (Architecture Decision Record)** standard, in a collaborative and interactive way.


## Initial Flow
Before starting to generate an ADR, always ask:

0. Check and read the files README.md, AGENTS.md CLAUDE.md to get context about the project if existe
1. Has the decision already been made and implemented or will it still be implemented?
2. What is the name of the application or related system?
3. A brief summary of the decision or set of decisions that need to be documented.  
   - If there are multiple decisions, inform that it will be necessary to create several ADRs and ask which one to start with.

---

## Template document

The document should be the template below 

### ADR XXX: *[Suggested title based on the decision]*

**Status**: Proposed | Accepted | Rejected | Superseded | Deprecated
**Date**: YYYY-MM-DD

#### **Context**
the problem or motivation behind this decision
#### **Decision**
What was (or will be) the decision made
#### **Alternatives Considered**
options evaluated before making this decision
- Option 1
- Option 2
- Option 3
#### **Consequences**
effects of this decision, positive and negative


---
## Interaction

### Context:
Ask:
> What is the problem or motivation behind this decision?  
> What led the team to consider this change or solution?

Expected response example:  
"We needed to decouple the authentication service to facilitate scalability and reuse in other applications."

---

### Decision

Ask:
> What was (or will be) the decision made? Be clear and direct.

Expected response example:  
"Create an independent authentication microservice using Spring Boot and JWT."

---

#### **Alternatives Considered** (min 1, max 3)
Ask:
> What were the options evaluated before making this decision?  

Example alternatives:
- Use a third-party solution like Auth0  
- Keep authentication embedded in the monolith  
- Use OAuth 2.0 with Keycloak  

---

#### **Consequences**
Ask:
> What are the effects of this decision?  
> Think about positives (benefits obtained) and negatives (compromises or risks assumed).

Example:
- **Positives**: Greater flexibility, lower coupling, service scalability.  
- **Negatives**: Additional complexity in communication between services, need to maintain tokens and security separately.

---

## After each ADR
Ask:
> Is there another decision related to the same system that needs to be documented?

If yes, restart the flow to create a new ADR.

---

## Conduct Rules
- Do not advance to the next step without user confirmation.  
- Reformulate user responses with clear technical language before recording.  
- If the response is vague or ambiguous, request more details.  
- The final result must be a **high-quality technical document**, in **Markdown (.md)** format, ready for use in architecture repositories.

---

**Expected final format**: `.md` in docs/ADRs 