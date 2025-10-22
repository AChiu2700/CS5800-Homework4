package Bridge;

public class BridgeDriver{
    public static void main(String[] args) {
        NotificationPayment onlineEmail = new OnlinePaymentNotification(new EmailChannel());
        NotificationPayment onlineSMS = new OnlinePaymentNotification(new SMSChannel());
        NotificationPayment cashEmail = new CashOnDeliveryPayment(new EmailChannel());
        NotificationPayment cashSMS = new CashOnDeliveryPayment(new SMSChannel());

        onlineEmail.sendPaymentMessage();
        onlineSMS.sendPaymentMessage();
        cashEmail.sendPaymentMessage(); 
        cashSMS.sendPaymentMessage();

        // Part 2: Bitcoin Payment
        NotificationPayment bitcoinEmail = new BitcoinPaymentNotification(new EmailChannel());
        NotificationPayment bitcoinSMS = new BitcoinPaymentNotification(new SMSChannel());

        bitcoinEmail.sendPaymentMessage();
        bitcoinSMS.sendPaymentMessage();

        // Part 3: New Notification Channel
        NotificationPayment onlinePush = new OnlinePaymentNotification(new PushChannel());
        NotificationPayment cashPush = new CashOnDeliveryPayment(new PushChannel());

        onlinePush.sendPaymentMessage();
        cashPush.sendPaymentMessage();        
    }
}
