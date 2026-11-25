package shop.tantangan;

import java.util.List;
import shop.model.Address;
import shop.model.Order;
import shop.notify.SmsChannel;
import shop.notify.WhatsAppChannel;
import shop.service.Notifier;

public class TantanganB {
    public static void main(String[] args) {
        Address alamat = new Address("Jl. Sudirman", "Padang");
        Order order = new Order("ORD-B1", alamat);

        Notifier notifier = new Notifier(List.of(
            new SmsChannel(),
            new WhatsAppChannel()
        ));

        notifier.notifyPaid(order, 135_000L);
    }
}