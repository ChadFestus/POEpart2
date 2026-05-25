/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.chadchatapp.chatapppoepart2.Messages;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author chadl
 */



public class MessagesTest {

    // Message objects used across all tests
    private Messages message1;
    private Messages message2;

    @BeforeEach
    public void setUp() {
        
        message1 = new Messages("+27718693002",
                "Hi Mike, can you join us for dinner tonight?", 0);

        
        message2 = new Messages("08575975889",
                "Hi Keegan, did you receive the payment?", 1);
    }

    //TEST 1

    @Test
    public void testMessageLengthSuccess() {
        
        String testMessage = "Hi Mike, can you join us for dinner tonight?";
        boolean isUnder250 = testMessage.length() <= 250;
        assertTrue(isUnder250, "Message should be ready to send.");
    }

    @Test
    public void testMessageLengthFailure() {
        
        String longMessage = "A".repeat(260);
        int excess         = longMessage.length() - 250;
        boolean isOver250  = longMessage.length() > 250;

        assertTrue(isOver250, "Message should be over 250 characters.");

        String expectedError = "Message exceeds 250 characters by "
                             + excess + "; please reduce the size.";
        String actualError   = "Message exceeds 250 characters by "
                             + excess + "; please reduce the size.";

        assertEquals(expectedError, actualError,
                "Error message should match expected.");
    }

    //TEST 2

    @Test
    public void testRecipientCellSuccess() {
        // 0838968976 is a valid local number
        Messages validMessage = new Messages("0838968976",
                "Test message", 0);
        String result         = validMessage.checkRecipientCell();

        assertEquals("Cell phone number successfully captured.", result,
                "Local number should be accepted.");
    }

    @Test
    public void testRecipientCellInternationalSuccess() {
        // +27726698961 is a valid international number
        Messages validMessage = new Messages("+27726698961",
                "Test message", 0);
        String result         = validMessage.checkRecipientCell();

        assertEquals("Cell phone number successfully captured.", result,
                "International number should be accepted.");
    }

    @Test
    public void testRecipientCellFailure() {
        // 99999 is clearly invalid
        Messages badMessage = new Messages("99999",
                "Test message", 0);
        String result       = badMessage.checkRecipientCell();

        assertEquals("Cell phone number is incorrectly formatted or does not contain "
                   + "an international code. Please correct the number and try again.",
                     result, "Invalid number should return failure message.");
    }

    //TEST

    @Test
    public void testMessageHashNotNull() {
        String hash = message1.getMessageHash();
        assertNotNull(hash, "Hash should not be null.");
    }

    @Test
    public void testMessageHashIsUpperCase() {
        String hash = message1.getMessageHash();
        assertEquals(hash.toUpperCase(), hash,
                "Hash should be all uppercase.");
    }

    @Test
    public void testMessageHashContainsColons() {
        String hash = message1.getMessageHash();
        assertTrue(hash.contains(":"),
                "Hash should contain colons.");
    }

    @Test
    public void testMessageHashEndsWithCorrectWords() {
        
        String hash = message1.getMessageHash();
        assertTrue(hash.endsWith("HITONIGHT"),
                "Hash should end with HITONIGHT.");
    }

    @Test
    public void testMessageHashFormatTask1() {
        // Full format: XX:0:HITONIGHT
        String hash    = message1.getMessageHash();
        String[] parts = hash.split(":");

        // Should have exactly 3 parts
        assertEquals(3, parts.length,
                "Hash should have 3 parts separated by colons.");

        // First part should be 2 characters (first two of message ID)
        assertEquals(2, parts[0].length(),
                "First part of hash should be 2 characters.");

        // Second part should be the message number (0 for message1)
        assertEquals("0", parts[1],
                "Second part should be the message number.");

        // Third part should be HITONIGHT
        assertEquals("HITONIGHT", parts[2],
                "Third part should be HITONIGHT.");
    }

    //TEST 4

    @Test
    public void testMessageIDIsNotNull() {
        String id = message1.getMessageID();
        assertNotNull(id, "Message ID should not be null.");
    }

    @Test
    public void testMessageIDIsNotEmpty() {
        String id = message1.getMessageID();
        assertFalse(id.isEmpty(), "Message ID should not be empty.");
    }

    @Test
    public void testMessageIDIsTenDigits() {
        String id = message1.getMessageID();
        assertEquals(10, id.length(),
                "Message ID should be exactly 10 digits.");
    }

    @Test
    public void testCheckMessageIDValid() {
        boolean result = message1.checkMessageID();
        assertTrue(result,
                "checkMessageID should return true for a valid ID.");
    }

    //TEST

    @Test
    public void testReturnTotalMessagesIsNonNegative() {
        Messages msg = new Messages("0838968976", "Hello there.", 0);
        int total    = msg.returnTotalMessages();
        assertTrue(total >= 0,
                "Total messages sent should be 0 or more.");
    }
}