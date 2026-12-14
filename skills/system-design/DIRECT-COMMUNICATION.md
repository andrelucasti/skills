# Direct communication extension

Opt-in addition to the system-design skill. Existing skill content and templates
are unchanged. Loading `SKILL.md` alone does not activate this extension or install
agents. Ask the coordinator to load this file as well.

## Activation
1. Load the base `SKILL.md`, then `references/direct-communication.md` and
   `assets/agents/direct-coordinator.md`. Apply this extension to how the existing
   specialist roster is created; do not create a second roster.
2. Use `assets/agents/direct-team.json` and `assets/agents/direct-specialist.md`
   to prepare the five roles. Read `references/direct-harnesses.md` before
   configuring any harness. Obtain approval before creating persistent agents,
   enabling experimental features, or spending resources on a live team.
3. Prefer native peer-to-peer messaging. Prove a specialist-to-specialist
   request/reply before calling the mode Direct. Creating profiles or receiving
   a tool's queued acknowledgement is not proof of working communication.
4. If unavailable, declare the actual mode: coordinator-mediated delegation,
   or sequential perspectives without subagents. Never simulate a direct exchange.

## Harness-driven import
Ask the current harness to read and execute `install.md`. It imports the skill
and profiles using its own supported tools; no Python installer, generator, or
launcher is required. The repository's unrelated `install.sh` is unchanged.

Session import is the default and makes no configuration writes. Persistent
registration requires an explicit destination and approval. Source profiles
remain under `assets/agents/profiles/` and native templates under
`assets/agents/native/`, all within this skill. Nested templates are not native
registrations and must not be reported as running agents.

The role manifest identifies each complete portable profile. Each profile
already includes the specialist rules and collaboration protocol; load it once
and supply the actual skill root, workspace, roster, and current session context.
The main conversation loads the coordinator instructions separately.

## Verification
Run `PYTHONDONTWRITEBYTECODE=1 python3 -m unittest discover -s skills/system-design/tests -p 'test_*.py' -v`.
Offline tests validate the import document, asset references and profile formats, not live LLM
communication. For runtime acceptance, execute the smoke test in the protocol
and retain actual message IDs, replies, and the selected mode in session state.
