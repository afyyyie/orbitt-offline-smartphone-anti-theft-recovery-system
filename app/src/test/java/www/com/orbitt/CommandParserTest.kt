package www.com.orbitt

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class CommandParserTest {

    private val validPin = "4829"

    @Test
    fun parsesTestCommandWithoutPin() {
        val result = CommandParser.parse("  test  ", validPin)
        assertNotNull(result)
        assertEquals(RecoveryAction.TEST, result?.action)
    }

    @Test
    fun parsesGetLocationCommandWithValidPin() {
        val result = CommandParser.parse("ORBITT 4829 GETLOCATION", validPin)
        assertNotNull(result)
        assertEquals(RecoveryAction.GET_LOCATION, result?.action)
    }

    @Test
    fun parsesGetContactWithArgument() {
        val result = CommandParser.parse("ORBITT 4829 GETCONTACT Mom", validPin)
        assertNotNull(result)
        assertEquals(RecoveryAction.GET_CONTACT, result?.action)
        assertEquals("Mom", result?.argument)
    }

    @Test
    fun parsesLockMsgPreservingMultiWordText() {
        val result = CommandParser.parse("ORBITT 4829 LOCKMSG Please call 9876543210", validPin)
        assertNotNull(result)
        assertEquals(RecoveryAction.LOCK_MSG, result?.action)
        assertEquals("Please call 9876543210", result?.argument)
    }

    @Test
    fun rejectsIncorrectPin() {
        val result = CommandParser.parse("ORBITT 0000 RING", validPin)
        assertNull(result)
    }

    @Test
    fun rejectsBlankConfiguredPin() {
        val result = CommandParser.parse("ORBITT 4829 BATTERY", "")
        assertNull(result)
    }

    @Test
    fun rejectsMissingRequiredArgument() {
        assertNull(CommandParser.parse("ORBITT 4829 GETCONTACT", validPin))
        assertNull(CommandParser.parse("ORBITT 4829 LOCKMSG   ", validPin))
    }

    @Test
    fun rejectsUnrelatedSmsMessages() {
        assertNull(CommandParser.parse("Your OTP is 482911", validPin))
    }
}
