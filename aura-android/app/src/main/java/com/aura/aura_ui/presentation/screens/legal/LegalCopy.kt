package com.aura.aura_ui.presentation.screens.legal

/**
 * In-app privacy policy, terms and open-source licence list — AURA Lite edition.
 * Lite has no Firebase backend, no sign-in, no analytics and no remote gate;
 * the text below describes exactly that. Derived from upstream AURA
 * (Dinesh210805/aura-android-use, AGPL-3.0).
 */

object LegalCopy {

    const val CONTACT_EMAIL = "dinesh210805@gmail.com"
    const val PRIVACY_URL = "https://aura-android-use.vercel.app/privacy"
    const val TERMS_URL = "https://aura-android-use.vercel.app/privacy#terms"

    // DRAFT — legal review pending.
    val PRIVACY = """
AURA Lite — Privacy Policy
Last updated: 2026-12-17

Who we are
AURA Lite is an on-device assistant that can see your screen and perform
actions for you when you ask it to. It is a lite derivative of the open-source
AURA project (AGPL-3.0).

No backend, no account, no analytics
AURA Lite has no server of its own, requires no sign-in, and sends no
analytics, crash reports or diagnostics anywhere. There is no Firebase, no
install registry, no blocklist and no remote kill switch. Everything runs on
your phone, or is sent directly from your phone to services YOU configure,
mainly an AI provider you choose with your own API key ("Bring Your Own Key").

What AURA Lite processes, and where it goes
• Voice: push-to-talk uses Android's speech recognizer — on the phone where
  that is available, otherwise your phone's default speech service, which may
  send your audio to its maker (often Google). There is no wake word. In live
  conversation mode your audio goes to your AI provider. Spoken replies use
  your phone's text-to-speech service.
• Screen content: while running a task, AURA Lite reads on-screen elements
  (accessibility tree) and can take screenshots and run on-device OCR (ML Kit)
  to decide what to tap or type. Known banking, payment and authenticator
  apps are blocked; you can add your own restricted apps.
• App inventory, notifications, contacts, memory, web research/search and
  paired computers (MCP server) work as in upstream AURA: data goes only to
  the AI provider you configured, only while carrying out something you asked
  for, and paired computers reach the phone directly over your local network.
  Contacts are matched on-device; your contact list is never uploaded.

Apart from the services named above, voice, screen content and app names go
ONLY to the AI provider you configured with your own key. None of it is copied
to any AURA server, because there isn't one.

On your phone, AURA Lite keeps session logs of what each task did for 30 days
by default. You can change that or delete them. They stay on your phone unless
you choose to share them.

Third-party AI providers — your key, their responsibility
Entering an API key creates a direct relationship between your device and that
provider; their privacy policy and terms govern what they do with anything
you send them. Choose your provider carefully.

Keys & secrets
Provider API keys are stored in Android's encrypted on-device preferences and
sent only to the provider you configured.

Data we sell
None. AURA Lite does not sell your data, and never will.

Your controls
Revoke any permission in Android Settings at any time. Clear stored memory,
learnings and activity logs from within the app. Remove a provider key at any
time to stop that provider receiving anything further.

Contact
Questions? Email $CONTACT_EMAIL.
""".trim()

    // DRAFT — legal review pending.
    val TERMS = """
AURA — Terms of Service
Last updated: 2026-11-06  (DRAFT — pending legal review)

Acceptable use
Use AURA only for lawful purposes and only to automate things you are allowed to
do on your own device and accounts. Do not use AURA to bypass security controls
or to access accounts that are not yours.

No account
AURA Lite requires no sign-in and has no backend.

You bring your own AI provider
AURA requires you to configure your own API key with a third-party AI provider
(e.g. Google Gemini). That provider's terms of service and privacy policy apply
to everything they receive from your device through AURA, in addition to these
terms. You are solely responsible for choosing a provider, complying with their
terms, and any cost, quota, or data-handling consequences of that choice. AURA
has no relationship with, and exercises no control over, your chosen provider.

AI can make mistakes
AURA is powered by AI and can misunderstand instructions or act incorrectly.
Always review important or irreversible actions. Sensitive actions ask for your
confirmation before proceeding, and known banking and payment apps are blocked by
AURA's own safety rules. Those rules are not an operating-system guarantee and
cannot cover every app.

No remote control
AURA Lite cannot be blocked, stopped or force-updated remotely. Updates are
manual: you install a new APK yourself when you choose to.

No warranty, limitation of liability
AURA is provided "AS IS", without warranties of any kind, express or implied. To
the maximum extent permitted by law, the developer is not liable for any direct,
indirect, incidental, or consequential damages arising from your use of the app,
from any action AURA takes on your instruction, or from any third-party AI
provider's handling of data you sent them. You use AURA, and any provider you
configure, entirely at your own risk.

Changes
These terms may be updated; continued use after an update means you accept the
new version.

Contact
$CONTACT_EMAIL.
""".trim()

    /** library name -> license. Seeded with the app's key dependencies. */
    val LICENSES: List<Pair<String, String>> = listOf(
        "Jetpack Compose" to "Apache License 2.0",
        "AndroidX Navigation Compose" to "Apache License 2.0",
        "Material Components (Material 3)" to "Apache License 2.0",
        "Kotlin & Coroutines" to "Apache License 2.0",
        "MCP Kotlin SDK" to "MIT License",
        "Ktor" to "Apache License 2.0",
        "kotlinx.serialization" to "Apache License 2.0",
        "ML Kit Text Recognition" to "Google ML Kit Terms",
        "Haze (backdrop blur)" to "Apache License 2.0",
        "AndroidX Lifecycle" to "Apache License 2.0",
    )
}
