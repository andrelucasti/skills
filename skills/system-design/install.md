# Import system-design into the current harness

You are the harness executing this document. Perform the import with your native
skill, agent, and file tools; do not generate or run an installation script.
This document is an explicit procedure, not an automatic post-install hook.

## 1. Discover the environment
1. Set `skill_root` to the directory containing this file, not the current workspace.
   Verify `SKILL.md`, `DIRECT-COMMUNICATION.md`, `references/direct-communication.md`,
   `assets/agents/direct-team.json`, and the profiles referenced by that manifest.
   Reject manifest paths that escape `skill_root` or follow external symlinks.
2. Identify the actual harness and available tools, not just the model/provider.
   Read `references/direct-harnesses.md`; verify native import/agent capabilities
   against the installed version or official documentation when necessary.
3. Identify the target workspace separately. Keep this skill's implementation
   inside `skill_root`; do not scatter agent files into the workspace root.

## 2. Select the import scope
- **Session import (default):** load the skill in place for this conversation.
  Do not create configuration directories, copy files, or change personal profiles.
- **Persistent import:** only when explicitly requested. Present the exact native
  destination and obtain approval before any write outside `skill_root`.
- If the user only says “import”, use session import and report that it will not
  persist across new conversations. Do not equate reading with native registration.

## 3. Import the skill
For a session import, use the native skill loader if this exact skill is already
registered; otherwise read its files directly. Load `SKILL.md`,
`DIRECT-COMMUNICATION.md`, `references/direct-communication.md`, and
`assets/agents/direct-coordinator.md`. The main conversation is the coordinator.
Load document templates only when needed. Preserve the skill's frontmatter and
manual invocation intent; do not change unrelated harness configuration.
The unchanged `SKILL.md` does not automatically load this installer or the direct
extension. In a new conversation, explicitly load the extension and profiles or
execute this document again in session mode; native registration is not a hook.

For an approved persistent import, verify the active runtime's supported location:

| Harness | Skill destination to verify before writing |
|---|---|
| Claude Code | Project `.claude/skills/system-design/`; personal scope requires separate approval. |
| Codex | Project `.agents/skills/system-design/`; personal scope requires separate approval. |
| Hermes | `skills/system-design/` under the active `HERMES_HOME`, not an assumed default profile. |
| Other | Discover the native skill mechanism; otherwise use session import. |

Prefer an already-configured external skill directory or supported in-place
registration. If copying is needed, copy only this allowlist: `SKILL.md`,
`install.md`, `DIRECT-COMMUNICATION.md`, `references/*.md`,
`assets/agents/direct-team.json`, `assets/agents/direct-specialist.md`,
`assets/agents/direct-coordinator.md`, `assets/agents/profiles/*.md`,
`assets/agents/native/claude-code/*.md`, `assets/agents/native/codex/*.toml`,
`assets/agents/native/hermes/*/SOUL.md`, `assets/agents/native/README.md`,
`assets/templates/*.md`, and `assets/templates/*.json`.
Never copy credentials, config, sessions, memories, logs, environments, caches,
symlink targets outside this allowlist, or unrelated repository files.

Resolve source/destination paths first. If they are the same, reuse the source.
Reject overlapping destinations nested inside the source. Read existing targets:
identical content is a no-op; conflicting or symlinked targets require resolution
with the user. Never overwrite user edits, delete another skill, or follow an
unexpected symlink. Refresh discovery with the supported mechanism, then read
back the exact destination and verify all local references before reporting it
registered. If discovery needs a new session, state that registration is pending.

## 4. Import the specialist profiles
Read `assets/agents/direct-team.json` and each role's `profile` file. Prepare exactly
five definitions named `system-design-architect`, `system-design-data`,
`system-design-qa`, `system-design-sre`, and `system-design-product`.
The portable profiles already contain the shared specialist rules and protocol;
do not duplicate those instructions. Supply the actual `skill_root`, workspace,
coordinator address, accepted decisions, session/round IDs, and context revision
when a specialist starts. Do not assume it inherits this conversation.

| Harness | Native profile import |
|---|---|
| Claude Code | Use `assets/agents/native/claude-code/` as definitions. Prefer supported session-scoped registration; otherwise pass the complete portable profile as the delegation instructions. |
| Codex | Use `assets/agents/native/codex/` as custom-agent templates when native registration is authorized. Otherwise pass the complete portable profile in each delegated task. |
| Hermes | Use portable profiles in native delegation. Persistent agents may use `assets/agents/native/hermes/` as SOUL templates, but creating profiles or a messaging roster requires separate explicit approval. |
| Other | Map the portable instructions to supported native delegation; otherwise apply sequential perspectives. |

Nested templates are not automatically discovered as native agents. If persistent
agent registration requires files outside the skill, do not create them without
specific approval. Preserve existing agent names, model/provider settings,
authentication, and memories. Inherit the active model unless the user requests
another; instructions alone are not a permission sandbox.

Importing definitions does not start agents. Ask before starting a live team or
incurring its model cost. Do not create five full independent processes just to
mark the profiles imported.

## 5. Activate collaboration and verify
When the user authorizes the design session, prefer direct peer messaging.
Run the real request/reply smoke test in `references/direct-communication.md`
before declaring Direct. If unavailable, use Mediated delegation; if delegation
is unavailable, use Sequential perspectives. Never invent messages or results.

The coordinator remains the only writer of canonical session records and PRD,
HLD, and LLD documents. Keep runtime setup distinct from project decisions.

Finish with a short report stating: detected harness; session or persistent scope;
source and any approved destination; five profiles prepared or missing; agents
actually started; communication mode (or Not tested); verification performed;
and any remaining permission/setup requirement. Do not call session-only loading
persistent installation, a prepared profile a running agent, or a queued message
a successful peer reply. If required tools are missing, report the exact blocker.
