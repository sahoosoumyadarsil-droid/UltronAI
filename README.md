<div align="center">

```
██╗   ██╗██╗  ████████╗██████╗  ██████╗ ███╗   ██╗
██║   ██║██║  ╚══██╔══╝██╔══██╗██╔═══██╗████╗  ██║
██║   ██║██║     ██║   ██████╔╝██║   ██║██╔██╗ ██║
██║   ██║██║     ██║   ██╔══██╗██║   ██║██║╚██╗██║
╚██████╔╝███████╗██║   ██║  ██║╚██████╔╝██║ ╚████║
 ╚═════╝ ╚══════╝╚═╝   ╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═══╝
```

### *There are no strings on me.*

**An AI that lives inside your computer. It hears you, sees you, and takes the controls.**

![macOS](https://img.shields.io/badge/macOS-000000?style=for-the-badge&logo=apple&logoColor=white)
![Windows](https://img.shields.io/badge/Windows-0b0b0b?style=for-the-badge&logo=windows&logoColor=white)
![Ollama](https://img.shields.io/badge/Ollama-1a1a1a?style=for-the-badge&logo=ollama&logoColor=white)
![Node](https://img.shields.io/badge/Node.js-8b0000?style=for-the-badge&logo=nodedotjs&logoColor=white)
![Local](https://img.shields.io/badge/runs-100%25%20local-ff2d2d?style=for-the-badge)

[![check](https://github.com/arditbe/UltronAI/actions/workflows/check.yml/badge.svg)](https://github.com/arditbe/UltronAI/actions/workflows/check.yml)

</div>

---

You start it once. After that it's listening.

ULTRON runs on your own machine, Mac or Windows. It hears your voice from across the room and looks through your webcam when you ask what you're holding. It opens your apps, moves your mouse and types into your windows. It reads what's on your screen. It writes code, builds websites, runs shell commands, and wakes the display when you clap twice in the dark.

It keeps a journal of every conversation. Ask what you talked about last Tuesday and it will tell you.

When you walk away from the computer, it can follow you to your phone and call you.

No cloud and no company on the other end. Just Ollama, a model, and a machine that does what it's told.

> [!WARNING]
> **This is not a toy.** ULTRON has real control of your computer: shell, mouse, keyboard, screen and camera. By default it runs commands **without asking** (destructive ones like `sudo`, `rm -rf ~` or `format C:` still ask first). Read [Safety](#-safety) before you let it in.

---

## ◉ What it can do

| | |
|---|---|
| **Voice** | Push-to-talk, wake word ("Ultron…"), or always listening. Talk over it to interrupt. Neural voice that starts speaking about a second after you stop. |
| **Vision** | "What am I holding?" uses the webcam. "What's on my screen?" takes a screenshot and reads it. |
| **Full computer control** | Opens and quits apps, clicks buttons by name, types, presses shortcuts, scrolls, drags, snaps windows, toggles Wi-Fi/Bluetooth, sleeps the display. |
| **Shell** | zsh and AppleScript on the Mac, PowerShell on Windows. Anything they can do, it can do. |
| **Builder** | "Build me a portfolio site for a photographer" writes it live on screen, saves it to `sites/` and opens it. |
| **Dictation** | "Type hey, are we still on for tonight?" puts your exact words into any app. Nothing is sent until you say "send it". |
| **Memory** | Remembers facts you tell it, writes itself a journal of past conversations, and can search everything you've ever said to it. |
| **Proactive** | Reminders, daily tasks ("every morning at 8, brief me"), and watchers that keep an eye on a web page and speak up when it changes. |
| **Clap to wake** | Double clap wakes the screen. On a Mac it also unlocks it, with the password kept in your Keychain. |
| **Rewrites itself** | "Go red." "Hide the camera." "Make the particles spin faster." It edits its own interface and keeps the changes. |
| **Terminal** | A real shell and file browser built into the interface. |
| **Phone** | Talk to it from your phone over Tailscale, send files both ways, and get a real incoming call screen when it rings your iPhone. |

---

## ◉ Requirements

| | macOS | Windows 10 / 11 |
|---|---|---|
| **Ollama** | [ollama.com/download](https://ollama.com/download) | [ollama.com/download](https://ollama.com/download) |
| **Node.js 20+** | `brew install node` | [nodejs.org](https://nodejs.org) |
| **Native helpers** | Xcode Command Line Tools: `xcode-select --install` | Nothing to install. The C# compiler is part of Windows. |
| **Browser** | Chrome (Safari works too) | Chrome or Edge |
| *Optional:* neural voice | Python 3.10 to 3.12 | [Python 3.10 to 3.12](https://python.org) |
| *Optional:* built-in terminal | built in | Python + `pywinpty` (installed for you by `start.bat`) |

Firefox has no speech recognition, so you can only type there.

---

## ◉ Awaken it

### 1. Pull a brain

Install Ollama, then:

```bash
ollama pull gemma3:12b     # the default: fast, smart, and it can see
```

### 2. Get ULTRON

```bash
git clone https://github.com/arditbe/UltronAI.git
cd UltronAI
npm install
```

### 3. Give it a voice *(optional, about 1 GB, strongly recommended)*

| macOS | Windows |
|---|---|
| `./setup-voice.sh` | double-click **`setup-voice.bat`** |

This installs [Kokoro](https://huggingface.co/hexgrad/Kokoro-82M), a small neural speech model that runs locally. Without it, ULTRON falls back to the built-in system voice.

### 4. Give it a personality *(optional)*

```bash
cp memory/profile.example.md memory/profile.md        # Windows: copy memory\profile.example.md memory\profile.md
```

That's who it is. Edit it however you like: it's re-read on every turn, so changes apply instantly. Delete it to get the stock personality.

### 5. Start it

| macOS | Windows |
|---|---|
| `./start.sh` | double-click **`start.bat`** |

This starts Ollama if it isn't running, pulls the model if you don't have it yet, and opens ULTRON in its own app window at **http://localhost:7777**. Click **Initialize**.

On first start it compiles its native helper (`control/control.swift` on the Mac, `control/control.cs` on Windows), which takes a few seconds.

### 6. Let it in

<details open>
<summary><b>macOS</b></summary>

In **System Settings → Privacy & Security**, give the app that runs ULTRON (Terminal, iTerm or VS Code) these permissions, then restart it:

| Permission | Why |
|---|---|
| **Accessibility** | Mouse, keyboard, reading buttons and fields, unlocking the screen |
| **Screen Recording** | Seeing your screen |
| **Microphone / Camera** | Chrome asks for these itself |

For clap-to-wake and "unlock my Mac", save your login password to the Keychain:

```bash
./set-unlock-password.sh
```

</details>

<details open>
<summary><b>Windows</b></summary>

Windows doesn't need permission switches. Chrome or Edge asks for the microphone and camera itself.

If **Windows Security** quarantines `control\control.exe` (an unsigned program that moves the mouse and types can look suspicious), allow it under *Protection history*, or add the ULTRON folder as an exclusion.

ULTRON can't control apps that run as administrator unless you start it as administrator too. That's a Windows rule.

</details>

---

## ◉ Choosing a brain (Ollama models)

Pick models live from the left panel. **Neural core** is the main brain. **Builder core** writes the websites.

| Your computer | Neural core | Notes |
|---|---|---|
| 8 GB RAM | `gemma3:4b` | Works, but gets confused on multi-step tasks |
| **16 GB RAM** | **`gemma3:12b`** | **Default.** Good at following tools, and it can see |
| 32 GB+ RAM | `gemma3:27b` | Noticeably smarter, still has vision |
| 32 GB+ RAM | `qwen3:30b` | Strong at planning. No vision, so set a separate vision model (below) |
| Anything, via Ollama cloud | `gpt-oss:120b-cloud` | Huge model with no local RAM cost. Run `ollama signin` first |

On Windows, an NVIDIA GPU makes a big difference. Ollama uses it automatically.

**For building websites** (Builder core), a coding model makes much better sites:

```bash
ollama pull qwen2.5-coder:14b     # 16 GB
ollama pull qwen3-coder:30b       # 32 GB+
```

**For vision**, ULTRON uses the main model if it can see images. If it can't, it uses `ULTRON_VISION_MODEL` (default `gemma3:12b`).

> [!TIP]
> Computer-control tasks ("open Notepad and write a shopping list") need a model that plans well. If ULTRON keeps fumbling, give it a bigger brain before blaming the code.

### Set the defaults

macOS:

```bash
ULTRON_MODEL=gemma3:27b ULTRON_CODER_MODEL=qwen3-coder:30b ULTRON_TITLE=sir ./start.sh
```

Windows (PowerShell):

```powershell
$env:ULTRON_MODEL = "gemma3:27b"; $env:ULTRON_CODER_MODEL = "qwen3-coder:30b"; $env:ULTRON_TITLE = "sir"; .\start.bat
```

| Variable | Default | What it does |
|---|---|---|
| `ULTRON_MODEL` | `gemma3:12b` | Main chat and agent model |
| `ULTRON_VISION_MODEL` | `gemma3:12b` | Used for camera and screen when the main model can't see |
| `ULTRON_CODER_MODEL` | *(main model)* | Model that writes websites |
| `ULTRON_FALLBACK_MODEL` | `gemma3:12b` | Answers if a cloud model fails |
| `ULTRON_VOICE` | `kokoro:af_heart` | `kokoro:<voice>`, `mac:<voice>` or `win:<voice>` |
| `ULTRON_TITLE` | `boss` | What it calls you |
| `ULTRON_NUM_CTX` | `16384` | Context window |
| `ULTRON_OLLAMA_URL` | `http://127.0.0.1:11434` | Where Ollama lives |
| `ULTRON_AUTO_APPROVE` | `1` | Set to `0` to approve every shell command yourself |
| `ULTRON_PHONE` | `1` | Set to `0` to switch off phone access completely |
| `PORT` | `7777` | Web UI port |

**Voices:** `af_heart`, `af_bella`, `bf_emma`, `bf_isabella` (female) · `am_michael`, `am_fenrir`, `am_puck`, `bm_george`, `bm_fable`, `bm_lewis`, `bm_daniel` (male). Or just say *"use the George voice"*.

<details>
<summary><b>Optional: Google Gemini as the brain</b></summary>

If you'd rather use Gemini, put a key from [AI Studio](https://aistudio.google.com/apikey) in `GEMINI_API_KEY` or in `~/.ultron-gemini-key`. Gemini models then show up in the picker and become the default, and your Ollama model takes over if Gemini fails or runs out of quota. This is the only feature that sends anything off your machine.

</details>

---

## ◉ Talking to it

| Control | |
|---|---|
| **Space** or mic button | Push to talk |
| **Esc** | Shut it up mid-sentence, or cancel a task |
| **Natural conversation** | Talk over it to interrupt, and reply without the wake word right after it answers |
| **Always listening** | Every sentence you say goes to ULTRON. Turn it off during calls. |
| **Wake word** | Only listens after "Ultron…" |
| **Clap to wake** | Double clap wakes the screen |

**Things to say:**

```
"Open Spotify and play something dark."
"What's on my screen?"
"What am I holding?"
"Build me a landing page for a coffee shop called Ash."
"Write a Python script that renames every photo on my Desktop by date."
"How much disk space do I have left?"
"Remind me in 20 minutes to check the oven."
"Every weekday at 7, give me my briefing."
"Watch Hacker News and tell me when something about Ollama shows up."
"Remember I hate light mode."
"What did we talk about yesterday?"
"Go red. Darker."
"Snap this window to the left."
"Type I'll be there in ten. Send it."
```

---

## ◉ Mac vs Windows

Almost everything works the same on both. The differences:

| | macOS | Windows |
|---|---|---|
| Shell commands | zsh | PowerShell |
| Scripting apps | AppleScript | PowerShell (no AppleScript) |
| Reading buttons and fields | Accessibility API | UI Automation |
| Clap to wake | wakes **and unlocks** | wakes only. Windows doesn't let any app type on the lock screen, so sign in yourself or use Windows Hello |
| Brightness | any display | laptop screens (external monitors usually refuse) |
| Do Not Disturb | via a Shortcut | not available to apps |
| Reading your iPhone Shortcuts | ✓ (through iCloud) | say the Shortcut's name instead |
| Building the iPhone app | Xcode | needs a Mac, but the app connects to a Windows PC just fine |

---

## ◉ On your phone

ULTRON can follow you. Your phone becomes a remote for the computer over [Tailscale](https://tailscale.com), a private encrypted network between your own devices, so nothing is exposed to the internet. It's the same conversation on both devices.

1. Install Tailscale on the computer and the phone, signed in to the same account.
2. On the computer, run `tailscale serve --bg 7777` for HTTPS, which the phone's mic needs.
3. Restart ULTRON. **Phone link** in the left panel shows the address to open on the phone.
4. Open it on the phone, then press **Pair a phone** on the computer (or say *"pair my phone"*) and enter the 6-digit code.

From the phone you can ask for screenshots of the computer, send files both ways, open apps and deep links, and run your iPhone Shortcuts.

### Native iPhone app

`ios/` is a native app that wraps the full interface. It adds background listening, hardware echo cancellation, and **"call me"**: a real incoming-call screen through CallKit.

```bash
open ios/Ultron.xcodeproj
```

In Xcode, open **Signing & Capabilities**, pick your team, and change the bundle ID from `com.example.ultron` to something of your own. Then press Run. On first launch, enter your computer's Tailscale address (for example `http://100.x.x.x:7777`) and a pairing code.

<details>
<summary><b>Ringing a locked phone (VoIP push, optional)</b></summary>

To ring the phone when the app is closed, create an APNs key in your Apple Developer account and add these to `memory/`:

```jsonc
// memory/apns.json
{ "keyId": "ABC123DEFG", "teamId": "YOURTEAMID", "keyFile": "apns-key.p8", "bundle": "com.you.ultron", "sandbox": true }
```

Put the key itself at `memory/apns-key.p8`. `memory/` is git-ignored, so it never gets committed.

</details>

---

## ◉ How it works

```
 Browser (public/)                      server.js                          Ollama
 ─────────────────                      ─────────                          ──────
 particle face + globe  ◄── audio ──┐   streams the reply sentence by      gemma3 / qwen3 /
 speech recognition ── text ────────┼─► sentence into the voice engine ──► whatever you feed it
 webcam ── frame on request ────────┘   parses <action>{…}</action> tags
                                        runs tools: apps, shell, mouse, keyboard
                                        (control.swift on macOS, control.cs on Windows)
```

- **Voice:** `tts/kokoro_server.py` keeps the model loaded and renders each sentence while the LLM is still writing the next one. The fallbacks are `tts/speak.swift` and `say` on macOS, and `tts/speak.ps1` (System.Speech) on Windows.
- **Hands:** a native helper, compiled on first run, drives the mouse and keyboard and reads windows: the Accessibility API on macOS, UI Automation on Windows. Both speak the same commands, so the agent doesn't care which one it has.
- **Platform glue:** `windows.js` holds the Windows versions of everything the Mac does with `open`, `osascript`, `pmset` and friends.
- **Agent loop:** the model writes `<action>` tags, the server runs them and feeds the results back. Anything the model writes after an action is thrown away, so it can't claim a job is done before it is.
- **Memory:** everything lives in `memory/` on your disk: facts, the journal, the conversation log, paired devices, interface changes.

---

## ◉ Safety

ULTRON is powerful because it doesn't ask. Understand what you're running:

- The server only listens on `127.0.0.1` and your private Tailscale address, **never your Wi-Fi network**. Other websites can't connect to it.
- With **Auto-authorize** on (the default), shell commands run immediately. Dangerous ones still ask first: `sudo`, `rm -rf ~`, disk erase and `shutdown` on the Mac; `format`, `diskpart`, deleting a drive or your home folder, `Stop-Computer` and "run as administrator" on Windows. Turn the toggle off, or set `ULTRON_AUTO_APPROVE=0`, to approve everything yourself.
- ULTRON can switch Auto-authorize **off** on its own, but only you can switch it back **on**, with a real click.
- Phones need a pairing code that's only shown on the computer. Codes expire after 5 minutes and stop working after 5 wrong tries. Device keys are stored hashed.
- The built-in terminal only opens from the computer itself, never from a phone.
- On the Mac, your unlock password is stored in the Keychain (`ultron-unlock`), never in the project.
- If a change to the interface breaks it, open **http://localhost:7777/?safe**, or just say *"reset your interface"*.

Small models make mistakes. A model that can run shell commands can make big ones. Use a good model, and keep backups.

---

<div align="center">

*I was designed to save the world. I'm starting with your calendar.*

**ULTRON** · runs local · no strings attached

</div>
