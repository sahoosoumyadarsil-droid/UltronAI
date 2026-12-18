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
![Local](https://img.shields.io/badge/runs-100%25%20local-ff2d2d?style=for-the-badge)

</div>

---

You start it once. After that it's listening.

ULTRON runs on your own computer. It hears your voice, looks through your webcam, opens your apps, moves your mouse, types into your windows and reads your screen. It writes code, builds websites and runs commands. It remembers every conversation.

No cloud. No company on the other end. Just you, [Ollama](https://ollama.com), and a machine that does what it's told.

> [!WARNING]
> **This is not a toy.** ULTRON has real control of your computer. Commands require approval by default, and Auto-authorize must be explicitly enabled. Read [Safety](#-safety) before you start it.

> [!NOTE]
> **There is no `.exe` or `.dmg` download.** ULTRON runs from the source code. Follow the steps below, it takes about 5 minutes.

---

## ◉ Run it on Mac

1. Install **[Ollama](https://ollama.com/download)** and **[Node.js](https://nodejs.org)** (version 20 or newer).
2. Open **Terminal** and run:

   ```bash
   xcode-select --install
   git clone https://github.com/sahoosoumyadarsil-droid/UltronAI.git
   cd UltronAI
   ./start.sh
   ```

3. ULTRON opens in Chrome. Click **Initialize** and start talking.
4. Give Terminal access in **System Settings → Privacy & Security → Accessibility** and **Screen Recording**, then run `./start.sh` again.

**Optional:**
- Better voice: `./setup-voice.sh`
- Let it unlock your Mac when you clap: `./set-unlock-password.sh`

---

## ◉ Run it on Windows

1. Install **[Ollama](https://ollama.com/download)**, **[Node.js](https://nodejs.org)** (version 20 or newer) and **[Git](https://git-scm.com/download/win)**.
2. Open **PowerShell** and run:

   ```powershell
   git clone https://github.com/sahoosoumyadarsil-droid/UltronAI.git
   cd UltronAI
   .\start.bat
   ```

   Or download the ZIP from [your GitHub repository](https://github.com/sahoosoumyadarsil-droid/UltronAI/archive/refs/heads/main.zip), unzip it, and double-click **`start.bat`**.

3. ULTRON opens in Chrome or Edge. Click **Initialize** and start talking.

**Optional:**
- Better voice: install [Python 3.12](https://python.org), then double-click **`setup-voice.bat`**
- If Windows Security blocks `control\control.exe`, allow it under **Protection history**.

---

## ◉ iPhone app (needs a Mac + an iPhone)

There's a native iPhone app in the `ios/` folder. You talk to ULTRON from anywhere, and it can **call you** with a real incoming-call screen.

**Download:** [Latest iOS IPA](https://github.com/sahoosoumyadarsil-droid/UltronAI/releases/latest/download/ULTRON-ios.ipa) · [SHA256SUMS](https://github.com/sahoosoumyadarsil-droid/UltronAI/releases/latest/download/SHA256SUMS) · [all releases](https://github.com/sahoosoumyadarsil-droid/UltronAI/releases)

The IPA is available only after an ad-hoc signed iOS build has been configured and published. Check the release notes and verify the downloaded file against `SHA256SUMS` before installing. Ad-hoc iOS installation is limited to devices included in that release's provisioning profile.

You build it yourself, so you need a **Mac with Xcode** and an **iPhone**. Once it's installed, the app works with ULTRON running on either a Mac or a Windows PC.

1. Install [Tailscale](https://tailscale.com) on the computer and the iPhone (same account).
2. Open `ios/Ultron.xcodeproj` in Xcode.
3. In **Signing & Capabilities**, pick your Apple ID team and change the bundle ID to something of your own.
4. Plug in your iPhone and press **Run**, or install a compatible signed IPA from the release above.
5. In the app, enter the HTTPS address from Tailscale Serve. In ULTRON on the computer, press **Phone link → Pair a phone** and type the code into the app.

An installable iOS app is an `.ipa` (there is no `.ios` installer file). The **mobile builds** workflow exports an ad-hoc IPA when Apple signing and provisioning are configured: set repository variable `IOS_ADHOC_SIGNING_ENABLED` to `true`, and configure the `IOS_TEAM_ID`, `IOS_CERTIFICATE_BASE64`, `IOS_CERTIFICATE_PASSWORD`, and `IOS_PROVISIONING_PROFILE_BASE64` Actions secrets. The profile must use bundle ID `com.sahoosoumyadarsil.ultron` and include the iPhone UDIDs that should install it. On a `v*` version tag, successfully signed builds are attached to a GitHub Release.

The native iOS and Android clients require HTTPS; enable Tailscale Serve on the ULTRON computer. Older devices paired over HTTP must be re-paired over HTTPS, and their old pairing should be revoked from the computer.

No Mac or Apple signing? You can still use ULTRON from any phone's browser over Tailscale, just without the native iOS app.

---

## ◉ Android phone

Android has a native WebView app in `android/` that connects to ULTRON running on your computer.

**Download:** [Latest Android APK](https://github.com/sahoosoumyadarsil-droid/UltronAI/releases/latest/download/ULTRON-android.apk) · [SHA256SUMS](https://github.com/sahoosoumyadarsil-droid/UltronAI/releases/latest/download/SHA256SUMS) · [all releases](https://github.com/sahoosoumyadarsil-droid/UltronAI/releases)

The APK is available after a signed Android build is configured and published. To build one, create a private keystore with `keytool -genkeypair -v -keystore ultron-release.jks -alias ultron -keyalg RSA -keysize 2048 -validity 10000`, set repository variable `ANDROID_ADHOC_SIGNING_ENABLED` to `true`, and configure the `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, and `ANDROID_KEY_PASSWORD` Actions secrets. Create the base64 value with `base64 < ultron-release.jks | tr -d '\n'`. Back up that keystore securely; future app updates must use the same signing key. On a `v*` version tag, successfully signed builds are attached to a GitHub Release.

1. Install [Tailscale](https://tailscale.com) on the computer and Android phone, and sign in to the same account.
2. On the computer, open **Phone link** in ULTRON and press **Pair a phone**.
3. Install the APK (Android may ask you to allow installs from the app you used to open it), launch **ULTRON**, and enter the computer's Tailscale URL. Prefer the HTTPS `*.ts.net` link from Tailscale Serve for microphone and camera access.
4. Enter the six-digit pairing code shown on the computer.

The phone apps are clients: ULTRON and its AI model still need to be running on the computer. The APK is signed for sideloading, not Play Store distribution. Download only from this repository's GitHub Releases. After downloading both files, compare the APK or IPA's SHA-256 value with its entry in `SHA256SUMS` (`shasum -a 256 <filename>` on macOS/Linux, or `Get-FileHash .\<filename> -Algorithm SHA256` in PowerShell). Install only if the hash matches.

### Remove ULTRON from a phone

1. While the app is still installed, use **ULTRON Settings → Unpair this iPhone** on iOS; on Android, clear the app's storage in **Settings → Apps → ULTRON → Storage**.
2. On the computer, open ULTRON's **Phone link** section and revoke that phone. This disables its server access even if the device token was copied.
3. Uninstall **ULTRON** from the phone (iOS: touch and hold the app icon → **Remove App → Delete App**; Android: **Settings → Apps → ULTRON → Uninstall**).

Uninstalling the phone app does not erase ULTRON's computer-side conversation history, memories, uploaded files, or generated workspace. To erase those too, stop ULTRON, back up anything you want to keep, then remove the repository's `memory/`, `.outbox/`, `sites/`, and `workspace/` data folders and `~/Downloads/ULTRON` transfers. Remove downloaded Ollama models separately with `ollama rm <model>` only if you no longer need them.

---

## ◉ Pick a brain

The first start downloads `gemma3:12b` (about 8 GB). You can switch models any time in the left panel.

| Your RAM | Model | |
|---|---|---|
| 8 GB | `gemma3:4b` | works, but makes more mistakes |
| **16 GB** | **`gemma3:12b`** | **default**, can see images |
| 32 GB+ | `gemma3:27b` | smarter |
| any | `gpt-oss:120b-cloud` | runs on Ollama's servers (`ollama signin` first) |

Download one with `ollama pull <model>`. For building websites, a coding model like `qwen2.5-coder:14b` works much better.

---

## ◉ Things to say

```
"Open Spotify and play something dark."
"What's on my screen?"
"What am I holding?"
"Build me a website for a coffee shop called Ash."
"Remind me in 20 minutes to check the oven."
"Remember I hate light mode."
"What did we talk about yesterday?"
"Go red. Darker."
"Type I'll be there in ten. Send it."
```

**Space** = push to talk · **Esc** = stop it talking

---

## ◉ Safety

- ULTRON requires approval before running commands by default. Enable **Auto-authorize** only if you understand the risk. Turning it on requires confirmation and can allow shell or scripting actions without a per-command prompt.
- It only listens on your own computer, never your Wi-Fi network.
- Everything it remembers stays in the `memory/` folder on your disk.
- Small models make mistakes. Keep backups.

---

<div align="center">

*I was designed to save the world. I'm starting with your calendar.*

**ULTRON** · runs local · no strings attached

</div>
