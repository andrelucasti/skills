# Harness activation notes

Execute `install.md` with the current harness's tools. No external installer or
launcher is required. Check installed-version support before native registration;
loading a template is not proof of discovery, a running agent, or peer messaging.
Keep implementations inside this skill; writes to native registries elsewhere
need explicit approval. Session import uses the portable profiles in place.

## Claude Code
- Templates: `assets/agents/native/claude-code/`. Use their names, descriptions,
  tool allowlists, and full instructions when supported.
- `--agents` defines agents at CLI startup, not by calling a tool in an existing
  conversation. Do not start a second Claude process merely to import profiles.
  In the current session, use supported native delegation with the full profile
  when session-scoped registration is unavailable.
- Persistent project skills use `.claude/skills/system-design/`; registering
  persistent custom agents in `.claude/agents/` is a separate approved action.
- If authorized, native named agents/teammates may communicate with `SendMessage`.
  Agent Teams is experimental; never enable it silently. Verify actual delivery,
  effective permissions, and roster liveness instead of assuming they exist.

Sources:
- https://code.claude.com/docs/en/skills.md
- https://code.claude.com/docs/en/sub-agents.md
- https://code.claude.com/docs/en/agent-teams.md

## Hermes
- Use the native skill loader for an already-registered source, or load files
  directly for a session import. Approved persistent skill imports belong under
  the active `HERMES_HOME` or an already-configured external skill directory.
- Pass each complete portable profile to native delegation. SOUL templates live
  under `assets/agents/native/hermes/`, including the coordinator.
- Creating a persistent agent through the supported UI or `hermes profile create`
  is separate from loading a role. Do not clone credentials, memory, or existing
  profiles. A fresh agent still needs its own model/auth setup.
- Direct messaging requires a surface exposing `message_agent`, actual roster
  addresses, and a real reply. Ordinary delegation and queued acknowledgements
  do not prove peer communication; use the declared fallback when unavailable.

Sources:
- https://hermesagent.com/docs/user-guide/features/skills.md
- https://hermesagent.com/docs/reference/profile-commands.md
- https://hermesagent.com/docs/user-guide/bot-mode.md

## Codex
- Templates: `assets/agents/native/codex/`, with `name`, `description`, and
  `developer_instructions`. Use full portable profiles for existing-session
  delegation if native custom-agent registration is unavailable or not approved.
- Approved persistent project skills use `.agents/skills/system-design/`.
  Persistent custom-agent files under `.codex/agents/` are separate registration,
  not something a nested template provides automatically.
- Preserve the active home, model/provider, and authentication. Custom agents
  inherit parent permissions; instructions do not create a read-only sandbox.

Sources:
- https://developers.openai.com/codex/skills.md
- https://developers.openai.com/codex/subagents.md

## Other runtimes
Load the portable profiles and map them to verified native delegation. Without
delegation, use Sequential. Without a real peer reply, do not report Direct.
Never invent import hooks, tools, registration APIs, or compatibility guarantees.
