# Native agent templates

Import these templates through `install.md` at the skill root; there is no
installation script or custom launcher.

- `claude-code/`: Markdown definitions with native frontmatter and read/message tools.
- `codex/`: TOML definitions with name, description, and developer instructions.
- `hermes/`: SOUL templates for the five specialists and the coordinator.

These files are source templates, not registered agents or live Hermes homes.
The canonical portable profiles are in `assets/agents/profiles/`; the role
manifest points to them. Portable and native versions contain the same role,
shared rules, and collaboration protocol. Update them together when rules change.

The importing harness must supply the actual skill root, workspace, and current
session context. Prefer session-scoped use. Writing native definitions outside
this skill or creating persistent profiles requires explicit user approval.
Never copy credentials or runtime state. Loading a profile does not start it or
prove peer communication; run the protocol smoke test only when authorized.
