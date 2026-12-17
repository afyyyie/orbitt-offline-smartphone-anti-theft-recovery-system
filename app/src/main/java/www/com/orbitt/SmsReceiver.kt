package www.com.orbitt

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Telephony

class SmsReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return

        val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
        if (messages.isNullOrEmpty()) return

        val sender = messages[0].originatingAddress ?: return
        val fullBody = messages.joinToString(separator = "") { it.messageBody ?: "" }

        val prefs = context.getSharedPreferences("orbitt_prefs", Context.MODE_PRIVATE)
        val savedPin = prefs.getString("security_pin", "") ?: ""

        val parsed = CommandParser.parse(fullBody, savedPin) ?: return

        val serviceIntent = Intent(context, RecoveryForegroundService::class.java).apply {
            putExtra("EXTRA_SENDER", sender)
            putExtra("EXTRA_ACTION", parsed.action.name)
            putExtra("EXTRA_ARGUMENT", parsed.argument)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(serviceIntent)
        } else {
            context.startService(serviceIntent)
        }
    }
}
