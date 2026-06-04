# GitHub Copilot CLI — Complete Mastery Guide
> Version: 1.0.59 | Updated: 2026-06-04

---

## Table of Contents
1. [What is Copilot CLI?](#1-what-is-copilot-cli)
2. [The Three Modes](#2-the-three-modes)
3. [Starting the CLI](#3-starting-the-cli)
4. [Interactive Slash Commands — The Core of Copilot CLI](#4-interactive-slash-commands)
5. [Sessions — Resume, Name, Share](#5-sessions)
6. [Permissions — Approving What Copilot Can Do](#6-permissions)
7. [Models & Reasoning](#7-models--reasoning)
8. [MCP Servers](#8-mcp-servers)
9. [Configuration & Settings](#9-configuration--settings)
10. [Advanced: Non-Interactive / Scripting Mode](#10-advanced-non-interactive--scripting-mode)
11. [Quick Reference Cheat Sheet](#11-quick-reference-cheat-sheet)
12. [Demo Script (Tomorrow's Walkthrough)](#12-demo-script)

---

## 1. What is Copilot CLI?

GitHub Copilot CLI is a **terminal-based AI coding agent**. Unlike a chatbot, it can:
- **Edit files** in your project
- **Run shell commands** (git, npm, docker, etc.)
- **Search your codebase**
- **Browse the web** and access GitHub APIs
- **Work autonomously** with or without your approval at each step

Think of it as having a senior developer right in your terminal.

**How to start it:**
```powershell
copilot
```

That is it. Everything else can be controlled from *inside* the session using `/commands`.

---

## 2. The Three Modes

| Mode | Description | Best For |
|------|-------------|----------|
| **Interactive** (default) | Chat back-and-forth, approve each step | Learning, exploratory tasks |
| **Plan** | Copilot drafts a plan first, you approve before it touches anything | Complex multi-file changes |
| **Autopilot** | Copilot runs everything automatically | When you trust it completely |

> You do not need to decide the mode before starting.
> You can **switch modes anytime** using `/commands` inside the session.

```
/plan        ? switch to plan mode
/autopilot   ? toggle autopilot on/off
```

---

## 3. Starting the CLI

The only time you use the terminal command is to **launch** copilot. Keep it simple:

```powershell
# Standard start — use this 90% of the time
copilot

# Start and immediately run a prompt (stays interactive after)
copilot -i "Explain the structure of this project"

# Name your session so you can resume it later
copilot --name="fix-auth-bug"

# Resume your most recent session
copilot --continue

# Resume by picker (shows all past sessions)
copilot --resume

# Resume a specific session by name
copilot --resume="fix-auth-bug"
```

> Once you are inside, use `/commands` for everything else.
> You rarely need to exit and relaunch.

---

## 4. Interactive Slash Commands

**This is the heart of Copilot CLI.** Once you are inside a session, type `/` to access all commands. No flags, no terminal syntax — just plain `/commands`.

---

### Coding & Agent Setup

| Command | What it does |
|---------|-------------|
| `/plan` | Draft a step-by-step plan before Copilot touches any file |
| `/diff` | Show all file changes made so far in this session |
| `/review` | Run a code review agent on your current changes |
| `/pr` | Operate on GitHub Pull Requests for the current branch |
| `/init` | Create an `AGENTS.md` with custom instructions for this repo |
| `/ide` | Connect to VS Code — file edits show as diffs in the editor |

---

### Session Control

| Command | What it does |
|---------|-------------|
| `/rewind` or `/undo` | **Undo the last turn AND revert all file changes it made** |
| `/compact` | Summarize history to free up context window space |
| `/context` | Show how much of the context window is used |
| `/usage` | Show token usage & stats for this session |
| `/resume` | Switch to a different session |
| `/rename` | Rename the current session |
| `/new` | Start a completely fresh conversation |
| `/share` | Save the session to a markdown file or GitHub Gist |
| `/copy` | Copy the last response to your clipboard |

---

### Permissions (No Restart Needed)

| Command | What it does |
|---------|-------------|
| `/allow-all` | Enable ALL permissions — tools, paths, and URLs |
| `/add-dir` | Add a folder Copilot is allowed to access |
| `/list-dirs` | See all directories Copilot can currently access |
| `/cwd` | Change or display the current working directory |
| `/reset-allowed-tools` | Reset all tool approvals back to default |

> **Tip:** When Copilot asks "Allow this tool?", you can approve once, for the session, or deny.
> `/allow-all` skips all future prompts for the rest of the session.

---

### Model & Mode Switching

| Command | What it does |
|---------|-------------|
| `/model` | Open an interactive picker to switch the AI model |
| `/autopilot` | Toggle autopilot mode on/off |
| `/plan` | Switch to plan mode (creates a plan before executing) |

---

### Help & Information

| Command | What it does |
|---------|-------------|
| `/help` | Show all available commands |
| `/env` | Show loaded instructions, MCP servers, skills, plugins |
| `/instructions` | View and toggle custom instruction files (AGENTS.md etc.) |
| `/changelog` | See what is new in recent CLI versions |
| `/memory` | Toggle cross-session memory (Copilot remembers facts across sessions) |
| `/experimental` | Enable/disable experimental features |
| `/theme` | Switch between dark / light / auto theme |
| `/version` | Show current CLI version |

---

### Other Useful Commands

| Command | What it does |
|---------|-------------|
| `/ask` | Ask a side question **without** adding it to conversation history |
| `/research` | Deep-research mode — searches GitHub + web for in-depth answers |
| `/delegate` | Send the task to GitHub — Copilot opens a PR for you |
| `/fleet` | Enable parallel subagents for complex multi-part tasks |
| `/search` | Search your conversation timeline |
| `/mcp` | Manage MCP server tools live |
| `/skills` | Manage skills (extra built-in capabilities) |
| `/agent` | Browse and select from available agents |
| `/voice` | Voice dictation mode |
| `/exit` | Exit the CLI |

---

### Referencing Files with @

Inside any message, type `@` to open a file picker and attach files to your prompt:

```
@src/auth.js    ? Copilot reads this file as part of your message
```

---

## 5. Sessions

Sessions let you **pause, resume, and share** your work — like git branches for conversations.

### Starting a Named Session
```powershell
copilot --name="my-feature"
```

### Resuming Inside a Session
```
/resume           ? open session picker
/rename           ? rename the current session
```

### Resuming from the Terminal
```powershell
copilot --continue               # resume the most recent session
copilot --resume                 # pick from all sessions
copilot --resume="my-feature"    # by name (case-insensitive)
copilot --resume=0cb916d         # by ID prefix (7+ hex chars)
```

### Sharing a Session
```
/share            ? save to a markdown file
/share gist       ? save to a secret GitHub Gist
```

### Token Management
```
/context          ? see how full the context window is
/compact          ? summarize history to free up space
```
> Use `/compact` when `/context` shows you are getting close to the limit.

---

## 6. Permissions

Copilot will ask for approval before running tools. You can approve, deny, or set blanket rules.

### Inside the Session (Recommended)
```
/allow-all              ? approve everything from here on
/add-dir C:\my-project  ? allow access to a specific folder
/list-dirs              ? see what folders are allowed
/reset-allowed-tools    ? reset all approvals
```

### At Launch (For Advanced / Scripting Use)
```powershell
# Allow everything up front (good for scripts)
copilot --allow-all

# Allow git commands but block git push specifically
copilot --allow-tool="shell(git:*)" --deny-tool="shell(git push)"

# Allow file writes, deny shell commands
copilot --allow-tool="write"
```

> **For new learners:** just use `/allow-all` inside the session.
> Launch flags are for scripts and CI pipelines — not day-to-day use.

---

## 7. Models & Reasoning

### Switch Model (Inside Session — Easiest Way)
```
/model     ? opens an interactive picker
```

### Available Models
| Model | Best For |
|-------|----------|
| `claude-sonnet-4.6` | Default — great balance of speed + quality |
| `claude-opus-4.8` | Hardest problems, deepest reasoning |
| `claude-haiku-4.5` | Simple / quick tasks |
| `gpt-5.2` | OpenAI general-purpose |
| `gpt-5.3-codex` | Code-focused tasks |
| `gpt-5.4-mini` | Fast and lightweight |

### Start with a Specific Model
```powershell
copilot --model claude-opus-4.8
```

### Reasoning Effort
Control how deeply the model thinks — useful for complex problems:
```powershell
copilot --effort high    # deeper reasoning
copilot --effort max     # maximum (slower but most thorough)
copilot --effort low     # faster for simple tasks
```

---

## 8. MCP Servers

MCP (Model Context Protocol) servers plug in extra tools — like GitHub APIs, databases, or custom services.

### Manage MCP Inside the Session
```
/mcp     ? view and configure MCP servers live
```

### Built-in: GitHub MCP
Copilot ships with a GitHub MCP server enabled by default (issues, PRs, repos, etc.).

### Adding Custom MCP Servers
Add servers permanently in: `~/.copilot/mcp-config.json`

---

## 9. Configuration & Settings

Config file: `~/.copilot/config.json`

Most settings are togglable live with `/commands`. You rarely need to edit the file directly.

### Toggle In-Session

| What you want | Command |
|---------------|---------|
| Switch model | `/model` |
| Enable memory | `/memory on` |
| Disable memory | `/memory off` |
| Change theme | `/theme dark` or `/theme light` |
| Enable experimental features | `/experimental` |
| View loaded instructions | `/instructions` |

### Key Config Values (Reference)

| Setting | Default | Description |
|---------|---------|-------------|
| `model` | `claude-sonnet-4.6` | Default model |
| `memory` | `true` | Remember facts across sessions |
| `autoUpdate` | `true` | Auto-download new CLI versions |
| `stream` | `true` | Streaming responses |
| `renderMarkdown` | `true` | Render markdown in terminal |
| `theme` | `auto` | dark / light / auto |
| `mouse` | `true` | Mouse support |
| `includeCoAuthoredBy` | `true` | Add Co-authored-by to commits |
| `keepAlive` | `off` | Prevent system sleep while working |

---

## 10. Advanced: Non-Interactive / Scripting Mode

> **Skip this while learning.** Come back when you need to automate tasks in scripts or CI pipelines.

Use `-p` to run a one-shot prompt and exit:

```powershell
# Run a task and exit
copilot -p "List all TODO comments" --allow-all

# Silent output (response only, no stats)
copilot -p "Summarize this week's commits" -s --allow-all

# JSON output
copilot -p "List all functions in main.js" --output-format json --allow-all

# Attach a file or image
copilot -p "Review this UI screenshot" --attachment ./screenshot.png --allow-all

# Save session to markdown after completion
copilot -p "Document this API" --share --allow-all
```

---

## 11. Quick Reference Cheat Sheet

```
-------- START --------
copilot                          just start
copilot --name="task-name"       start with a name
copilot --continue               resume latest session
copilot --resume                 pick a session

-------- INSIDE THE SESSION (/commands) --------
/plan          draft a plan before touching any files
/diff          see all file changes made this session
/rewind        undo last turn + revert file changes
/allow-all     approve all tools (no more prompts)
/add-dir       allow access to a folder
/model         switch AI model
/context       see token usage
/compact       free up context window space
/share         save session to markdown
/research      deep-research using GitHub + web
/ask           side question (not added to history)
/new           start fresh conversation
/exit          quit

-------- @ FILE MENTION --------
@src/auth.js   attach a file to your message

-------- MODES (toggle anytime, no restart) --------
/plan          plan mode — review before execute
/autopilot     autopilot — runs without asking
```

---

## 12. Demo Script

A suggested walkthrough for your demo tomorrow.

---

### Part 1 — Start & Basic Chat (5 min)
```powershell
copilot
```
Inside the session:
```
"What tools do you have available?"
"Show me the current directory structure"
```
**Point:** It is conversational — just type what you want.

---

### Part 2 — Make a Code Change (5 min)
```
"Add a hello world function to a new file called demo.js"
```
Approve the tool when prompted. Then:
```
/diff          ? show what changed
/rewind        ? undo it completely
```
**Point:** `/rewind` is your safety net. Nothing is permanent.

---

### Part 3 — Plan Mode (5 min)
```
/plan
```
Then:
```
"Add input validation to the login form"
```
Show the plan ? edit it ? approve ? it executes.

**Point:** You review the full strategy before a single file is touched.

---

### Part 4 — Permissions Live (3 min)
```
"Run git status"
```
Copilot asks for approval ? approve for the session. Then:
```
/allow-all     ? no more prompts for this session
```
**Point:** You control permissions live without restarting.

---

### Part 5 — Session Management (3 min)
```
/rename        ? give it a meaningful name
/context       ? show token usage
/compact       ? summarize to save tokens
```
Exit and resume:
```powershell
copilot --resume="demo-session"
```
**Point:** Sessions are resumable — like bookmarks for your work.

---

### Part 6 — Model Switching (2 min)
```
/model         ? interactive picker, switch mid-session
```
**Point:** Different models for different tasks, no restart required.

---

### Part 7 — AGENTS.md (3 min)
```
/init          ? generates AGENTS.md for this repo
```
Open the file. Explain: Copilot reads this on every startup to understand your project — your stack, your conventions, your preferences.

---

### Key Talking Points
- "Just type `copilot` and start talking"
- "Everything is `/commands` — no flags to memorize"
- "`/rewind` means nothing is ever truly permanent"
- "Plan mode: full strategy review before any code is written"
- "`AGENTS.md` makes Copilot project-aware from day one"
- "Sessions are resumable — you never lose your work"

---

*Type `/help` inside any session to see every available command.*
