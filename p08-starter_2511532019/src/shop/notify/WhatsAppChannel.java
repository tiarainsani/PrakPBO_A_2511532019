package shop.notify;

import shop.model.Order;
import shop.util.Rupiah;

public class WhatsAppChannel implements NotificationChannel {
    @Override
    public void send(Order order, long amount) {
        System.out.println("[WA] " + order.getAddress().getRecipient() + ": pesanan "
                + order.getOrderId() + " sudah dibayar (" + Rupiah.format(amount) + ")");
    }
}