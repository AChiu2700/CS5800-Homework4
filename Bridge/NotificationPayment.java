package Bridge;

abstract public class NotificationPayment {
       protected final NotificationChannel channel;

       protected NotificationPayment(NotificationChannel channel) {
           this.channel = channel;
       } 

       public abstract void sendPaymentMessage();
}

class OnlinePaymentNotification extends NotificationPayment {
       public OnlinePaymentNotification(NotificationChannel channel) {
           super(channel);
       }

       @Override
       public void sendPaymentMessage() {
           channel.sendNotification("Online Payment processed successfully.");
       }
}

class CashOnDeliveryPayment extends NotificationPayment {
       public CashOnDeliveryPayment(NotificationChannel channel) {
           super(channel);
       }

       @Override
       public void sendPaymentMessage() {
           channel.sendNotification("Cash on Delivery Payment will be collected at delivery.");
       }
}

class BitcoinPaymentNotification extends NotificationPayment {
       public BitcoinPaymentNotification(NotificationChannel channel) {
           super(channel);
       }

       @Override
       public void sendPaymentMessage() {
           channel.sendNotification("Bitcoin Payment confirmed.");
       }
}
