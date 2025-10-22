package Bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
public class BridgeTests {
    
    @Test
    void testEmailChannel(){
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        NotificationChannel emailChannel = new EmailChannel();
        emailChannel.sendNotification("Test Email Message");

        String expectedOutput = "Email Notification: Test Email Message" + System.lineSeparator();
        assertEquals(expectedOutput, outputStream.toString());
    }

    @Test
    void testSMSChannel(){
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        NotificationChannel smsChannel = new SMSChannel();
        smsChannel.sendNotification("Test SMS Message");

        String expectedOutput = "SMS Notification: Test SMS Message" + System.lineSeparator();
        assertEquals(expectedOutput, outputStream.toString());
    }

    @Test
    void testPushChannel(){
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        NotificationChannel pushChannel = new PushChannel();
        pushChannel.sendNotification("Test Push Message");

        String expectedOutput = "Push Notification: Test Push Message" + System.lineSeparator();
        assertEquals(expectedOutput, outputStream.toString());
    }

    @Test
    void testOnlinePaymentNotificationWithEmail(){
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        NotificationPayment notification = new OnlinePaymentNotification(new EmailChannel());
        notification.sendPaymentMessage();

        String expectedOutput = "Email Notification: Online Payment processed successfully." + System.lineSeparator();
        assertEquals(expectedOutput, outputStream.toString());
    }

    @Test
    void testCashOnDeliveryPayment(){
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        NotificationPayment notification = new CashOnDeliveryPayment(new SMSChannel());
        notification.sendPaymentMessage();

        String expectedOutput = "SMS Notification: Cash on Delivery Payment will be collected at delivery." + System.lineSeparator();
        assertEquals(expectedOutput, outputStream.toString());
    }

    @Test 
    void testBitcoinPayment(){
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        NotificationPayment notification = new BitcoinPaymentNotification(new PushChannel());
        notification.sendPaymentMessage();

        String expectedOutput = "Push Notification: Bitcoin Payment confirmed." + System.lineSeparator();
        assertEquals(expectedOutput, outputStream.toString());
    }   
} 


