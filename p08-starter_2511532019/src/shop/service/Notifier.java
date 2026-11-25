package shop.service;

import java.util.List;
import shop.model.Order;
import shop.notify.NotificationChannel;
import shop.notify.SmsChannel;

public class Notifier {
    private final List<NotificationChannel> channels;

    public Notifier() {
        this(List.of(new SmsChannel()));
    }

    public Notifier(List<NotificationChannel> channels) {
        if (channels == null || channels.isEmpty()) {
            throw new IllegalArgumentException("Minimal harus ada satu saluran notifikasi");
        }
        this.channels = List.copyOf(channels);
    }

    public void notifyPaid(Order order, long amount) {
        for (NotificationChannel channel : channels) {
            channel.send(order, amount);
        }
    }
}