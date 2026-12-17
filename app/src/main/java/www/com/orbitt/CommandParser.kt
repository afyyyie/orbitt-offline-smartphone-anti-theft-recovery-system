package www.com.orbitt

enum class RecoveryAction {
    GET_LOCATION,
    GET_CONTACT,
    RING,
    RING_OFF,
    BATTERY,
    LOCK,
    LOCK_MSG,
    TEST
}

data class ParsedCommand(
    val action: RecoveryAction,
    val argument: String? = null
)

object CommandParser {

    /**
     * Parses incoming SMS strings matching:
     *   - TEST
     *   - ORBITT <PIN> <ACTION> [OPTIONAL_ARG]
     */
    fun parse(rawMessage: String, expectedPin: String): ParsedCommand? {
        val trimmed = rawMessage.trim()
        if (trimmed.equals("TEST", ignoreCase = true)) {
            return ParsedCommand(RecoveryAction.TEST)
        }

        val tokens = trimmed.split(Regex("\\s+"), limit = 4)
        if (tokens.size < 3 || !tokens[0].equals("ORBITT", ignoreCase = true)) {
            return null
        }

        val incomingPin = tokens[1]
        if (expectedPin.isBlank() || incomingPin != expectedPin) {
            return null
        }

        val actionToken = tokens[2].uppercase()
        val argument = if (tokens.size == 4) tokens[3].trim() else null

        return when (actionToken) {
            "GETLOCATION" -> ParsedCommand(RecoveryAction.GET_LOCATION)
            "GETCONTACT" -> if (!argument.isNullOrBlank()) ParsedCommand(RecoveryAction.GET_CONTACT, argument) else null
            "RING" -> ParsedCommand(RecoveryAction.RING)
            "RINGOFF" -> ParsedCommand(RecoveryAction.RING_OFF)
            "BATTERY" -> ParsedCommand(RecoveryAction.BATTERY)
            "LOCK" -> ParsedCommand(RecoveryAction.LOCK)
            "LOCKMSG" -> if (!argument.isNullOrBlank()) ParsedCommand(RecoveryAction.LOCK_MSG, argument) else null
            else -> null
        }
    }
}
