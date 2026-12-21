# Aster MD automation project

## Before you touch this repo

- Read the skills `selenium-java-code-style` and `astermd-automation-framework` in `C:/Users/CODECLOUDS-AYAN/.codex/skills/` before writing, fixing or reviewing any code here, and follow them exactly (Ayan's own style: change only what is asked, locators only in `Locaters`, one step per line, Boolean visibility check plus assert per locate step, his logging and naming).
- Never commit or push; when he asks, give the two-block commands from the `git-manual-push-commands` skill.
- Never run the suite XMLs, TestNG classes or live data providers to verify a change; they create real staging orders. Compile-check into a temp folder instead, and run a single method only when he asks.
- Never change the active data rows in `Store/Frontend_Store_Front.java` unless he asks; they are his.

Read and follow the shared AsterMD instructions in `C:/Users/CODECLOUDS-AYAN/eclipse-workspace/AGENTS.md` when working from this project, including in sessions opened directly at this Git root. That file defines the local Registry PRD reference protocol and the NothingLeft bug-reporting workflow. The Registry is a separate repository and is read-only by default.

## AsterMD Registry PRD reference protocol

- Automatically consult the local Registry for AsterMD requirements, product behavior, QA and bug validation, and automation work involving business rules. The separate `main` checkout is `C:/Users/CODECLOUDS-AYAN/OneDrive/Documents/Automation Projects/Prd-Repo` (upstream `https://vcs.besimplified.net/health/registry.git`). Use the session-independent, full-text Registry snapshot first. Run `node "C:/Users/CODECLOUDS-AYAN/eclipse-workspace/.agents/astermd-prd-memory/registry.cjs" search <keywords>` to locate sections and `read <path> [first [last]]` to retrieve exact source lines. Follow cross-references through the snapshot and open the Registry when a needed file is outside the snapshot or an authorized edit requires it.
- Check the scope, rollout status, and any conflicting or superseded requirements. Cite the PRD filename, section number and heading, line numbers, and a short quote where useful. Distinguish documented requirements, observed behavior, interpretations, gaps, contradictions, and open product questions.
- Compare bug evidence against the applicable requirements and follow the shared NothingLeft workflow. For automation, preserve the existing framework, reusable methods, coding conventions, and reporting. Distinguish application defects from automation defects.
- The lookup verifies the Registry branch, HEAD, and in-scope changes without refreshing. Report local freshness separately from remote, consult `conflicts <topic>` and follow competing citations. Use `refresh` or `rebuild` only for explicitly authorized maintenance on clean main. Report the saved revision and unverified freshness if the Registry is unavailable. Disclose any known staleness or local changes before an operation that could alter the checkout. Treat the Registry as read-only unless a PRD edit is explicitly requested. Follow the shared instructions for minimal PRD edits, exact diffs, and Git operations that require explicit authorization.
