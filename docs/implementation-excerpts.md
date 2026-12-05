
# ORBITT — Selected Implementation Excerpts

This document presents selected Kotlin implementation excerpts from ORBITT, an offline smartphone anti-theft and recovery system.

The excerpts highlight important application components and demonstrate how incoming SMS commands are received, validated and processed.

> These are selected excerpts from the project implementation, not a complete, independently buildable Android Studio source release.

---

## 1. SMS Broadcast Receiver

**File:** `SmsReceiver.kt`  
**Language:** Kotlin  
**Component:** Android BroadcastReceiver

### Overview

The SMS Broadcast Receiver listens for incoming SMS messages and identifies commands intended for ORBITT.

It extracts the sender and message content, filters irrelevant messages, and processes valid commands in a background thread.

### Implementation

```kotlin
package www.com.orbitt

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Telephony
import android.telephony.SmsMessage
import android.util.Log
import kotlin.concurrent.thread

/**
 * SmsReceiver — listens for incoming SMS and executes remote commands.
 * Fixed for case-insensitivity and robust background execution.
 */
class SmsReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "ORBITT_SMS"
    }

    override fun onReceive(context: Context, intent: Intent) {

        if (intent.action != "android.provider.Telephony.SMS_RECEIVED") return

        val messages: Array<SmsMessage> = try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                Telephony.Sms.Intents.getMessagesFromIntent(intent)
            } else {
                @Suppress("DEPRECATION")
                val pdus = intent.extras?.get("pdus") as? Array<*> ?: return
                pdus.mapNotNull {
                    SmsMessage.createFromPdu(it as ByteArray)
                }.toTypedArray()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse SMS intent: ${e.message}")
            return
        }

        if (messages.isEmpty()) return

        val sender = messages[0].displayOriginatingAddress ?: return
        val body = messages.joinToString("") {
            it.messageBody ?: ""
        }.trim()

        val upperBody = body.uppercase()

        // Ignore messages that don't start with ORBITT or TEST
        if (!upperBody.startsWith("ORBITT") && upperBody != "TEST") return

        // Prevent infinite loops by ignoring automated replies
        if (
            upperBody.startsWith("ORBITT:") ||
            upperBody.startsWith("ORBITT BATTERY:") ||
            upperBody.startsWith("ORBITT STATUS:") ||
            upperBody.startsWith("ORBITT CONTACTS FOR ") ||
            upperBody.startsWith("ORBITT LOCATION:") ||
            upperBody.startsWith("ORBITT ERROR [")
        ) {
            return
        }

        Log.i(TAG, "ORBITT Command Received: [$body] from [$sender]")

        // Keep the receiver alive during background processing
        val pendingResult = goAsync()

        thread(name = "orbitt-sms-worker", isDaemon = false) {
            try {
                processCommand(context, sender, body, upperBody)
            } catch (e: Exception) {
                Log.e(TAG, "Fatal error in SMS processor: ${e.message}", e)
            } finally {
                pendingResult.finish()
                Log.d(TAG, "Background SMS processing finished")
            }
        }
    }

    private fun processCommand(
        context: Context,
        sender: String,
        body: String,
        upperBody: String
    ) {

        // TEST command - quick check if the app is alive
        if (upperBody == "TEST") {
            val batt = BatteryHelper.getBatteryPercent(context)
            sendReply(
                context,
                sender,
                "ORBITT: Active ✓. Phone is reachable. Battery: $batt%"
            )
            return
        }

        // Parse command structure: ORBITT <PIN> <COMMAND>
        val parts = body.split("\\s+".toRegex()).filter {
            it.isNotBlank()
        }

        if (parts.size < 3) {
            Log.w(TAG, "Incomplete command received from $sender")
            sendReply(
                context,
                sender,
                "ORBITT: Invalid format. Use: ORBITT <PIN> <COMMAND>"
            )
            return
        }

        val inputPin = parts[1]
        val command = parts[2].uppercase()
        val args = if (parts.size > 3) {
            parts.subList(3, parts.size).joinToString(" ")
        } else {
            ""
        }

        // Validate PIN stored in SecurePrefs
        val storedPin =
            SecurePrefsHelper.getString(context, "passcode") ?: ""

        if (storedPin.isBlank()) {
            sendReply(
                context,
                sender,
                "ORBITT: PIN not set. Please open the app and set a password."
            )
            return
        }

        // Case-insensitive PIN check
        if (!inputPin.equals(storedPin, ignoreCase = true)) {
            Log.w(TAG, "Unauthorized access attempt from $sender (Wrong PIN)")
            sendReply(context, sender, "ORBITT: Access denied. Incorrect PIN.")
            return
        }

        // Valid PIN - dispatch to command handler
        Log.i(TAG, "PIN Verified. Executing command: $command")
        SmsCommandHandler.handle(context, sender, command, args)
    }

    private fun sendReply(context: Context, to: String, message: String) {
        SmsCommandHandler.reply(context, to, message)
    }
}
```

### Key implementation points

- **SMS reception:** Uses Android's `BroadcastReceiver` to listen for incoming SMS messages.
- **Message extraction:** Retrieves the originating address and combines the SMS message body.
- **Command filtering:** Processes messages beginning with `ORBITT` and the special `TEST` command.
- **Background execution:** Uses `goAsync()` and a worker thread for command processing.
- **PIN authentication:** Checks the supplied PIN against the stored passcode before dispatching normal commands.
- **Command handling:** Passes authenticated commands to `SmsCommandHandler`.
- **SMS responses:** Uses the command handler's reply function to send responses.

### Referenced components

The implementation uses the following additional project components:

- `BatteryHelper`
- `SecurePrefsHelper`
- `SmsCommandHandler`

Their implementations are not included in this excerpt.

---

*More selected implementation excerpts will be added as the project documentation is completed.*
