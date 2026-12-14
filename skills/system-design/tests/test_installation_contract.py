"""Static import-contract checks; these tests do not install or launch agents."""
import json
from pathlib import Path
import re
import unittest

try:
    import tomllib
except ImportError:
    tomllib = None

ROOT = Path(__file__).resolve().parents[1]


def text(relative):
    return (ROOT / relative).read_text(encoding="utf-8")


class InstallationContractTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.manifest = json.loads(text("assets/agents/direct-team.json"))
        cls.roles = cls.manifest["roles"]
        cls.instructions = text("install.md")

    def test_import_has_explicit_session_and_persistent_scopes(self):
        self.assertIn("Session import (default)", self.instructions)
        self.assertIn("Persistent import", self.instructions)
        self.assertIn("approval before any write outside", self.instructions)
        self.assertIn("Do not equate reading with native registration", self.instructions)

    def test_import_has_no_installation_script_dependency(self):
        self.assertIn("do not generate or run an installation script", self.instructions)
        production_python = [path for path in ROOT.rglob("*.py") if ROOT / "tests" not in path.parents]
        self.assertEqual(production_python, [])
        self.assertFalse((ROOT / "assets/harnesses").exists())

    def test_manifest_has_five_unique_complete_profiles_inside_skill(self):
        self.assertEqual(len(self.roles), 5)
        self.assertEqual(len({role["id"] for role in self.roles}), 5)
        for role in self.roles:
            with self.subTest(role=role["id"]):
                self.assertRegex(role["id"], r"^[a-z][a-z0-9-]*$")
                path = ROOT / role["profile"]
                self.assertTrue(path.resolve().is_relative_to(ROOT.resolve()))
                self.assertTrue(path.is_file())
                self.assertIn(role["focus"], path.read_text(encoding="utf-8"))

    def test_profiles_include_current_shared_rules_and_protocol(self):
        shared = text("assets/agents/direct-specialist.md").strip()
        protocol = text("references/direct-communication.md").strip()
        for role in self.roles:
            with self.subTest(role=role["id"]):
                profile = text(role["profile"])
                self.assertIn(shared, profile)
                self.assertIn(protocol, profile)
                self.assertIn("skill_root", profile)

    def test_claude_templates_match_portable_profiles_and_limit_tools(self):
        for role in self.roles:
            name = "system-design-" + role["id"]
            with self.subTest(role=name):
                template = text("assets/agents/native/claude-code/" + name + ".md")
                _, header, body = template.split("---", 2)
                self.assertIn("name: " + name, header)
                self.assertIn("model: inherit", header)
                tool_field = re.search(r"^tools: (.+)$", header, re.M)
                assert tool_field is not None, "Missing native tools field"
                tools = tool_field.group(1).split(", ")
                self.assertEqual(tools, ["Read", "Glob", "Grep", "SendMessage"])
                self.assertEqual(body.strip(), text(role["profile"]).strip())

    @unittest.skipIf(tomllib is None, "TOML syntax check requires Python 3.11+")
    def test_codex_templates_parse_and_match_portable_profiles(self):
        assert tomllib is not None
        for role in self.roles:
            name = "system-design-" + role["id"]
            with self.subTest(role=name):
                template = tomllib.loads(text("assets/agents/native/codex/" + name + ".toml"))
                self.assertEqual(set(template), {"name", "description", "developer_instructions"})
                self.assertEqual(template["name"], name)
                self.assertEqual(template["developer_instructions"].strip(), text(role["profile"]).strip())

    def test_hermes_templates_match_profiles_and_include_coordinator(self):
        for role in self.roles:
            name = "system-design-" + role["id"]
            with self.subTest(role=name):
                self.assertEqual(text("assets/agents/native/hermes/" + name + "/SOUL.md").strip(), text(role["profile"]).strip())
        coordinator = text("assets/agents/native/hermes/system-design-coordinator/SOUL.md")
        self.assertIn(text("assets/agents/direct-coordinator.md").strip(), coordinator)
        self.assertIn(text("references/direct-communication.md").strip(), coordinator)

    def test_documented_source_asset_paths_resolve(self):
        documents = ["install.md", "DIRECT-COMMUNICATION.md", "references/direct-harnesses.md", "SKILL.md"]
        for document in documents:
            paths = re.findall(r"`((?:assets/|references/)[^`]+)`", text(document))
            for path in paths:
                with self.subTest(document=document, path=path):
                    if any(char in path for char in "*?["):
                        self.assertTrue(list(ROOT.glob(path)))
                    else:
                        self.assertTrue((ROOT / path).exists())

    def test_runtime_verification_is_separate_from_import(self):
        for value in ["Direct", "Mediated", "Sequential", "Not tested", "Ask before starting a live team", "real request/reply smoke test"]:
            self.assertIn(value, self.instructions)
        self.assertIn("Never copy credentials", self.instructions)
        self.assertIn("conflicting or symlinked targets", self.instructions)

    def test_active_docs_do_not_reference_retired_scripts_or_bundle(self):
        retired = ["project_agents.py", "prepare_direct_team.py", "launch_project_agent.py", "assets/harnesses/"]
        for path in ROOT.rglob("*.md"):
            for value in retired:
                with self.subTest(path=str(path.relative_to(ROOT)), value=value):
                    self.assertNotIn(value, path.read_text(encoding="utf-8"))

    def test_skill_has_a_single_discovery_entrypoint(self):
        self.assertEqual(list(ROOT.rglob("SKILL.md")), [ROOT / "SKILL.md"])


if __name__ == "__main__":
    unittest.main()
