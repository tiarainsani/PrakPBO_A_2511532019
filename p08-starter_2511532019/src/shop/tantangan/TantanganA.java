package shop.tantangan;

import shop.discount.NoDiscount;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.service.Bill;
import shop.service.OrderCalculator;
import shop.shipping.RegularRate;
import shop.shipping.SameDayRate;
import tools.NimParams;

public class TantanganA {
    public static void main(String[] args) {
        PhysicalProduct buku = new PhysicalProduct("BK-1", "Buku OOP", 100_000L, 3_500);
        Address alamat = new Address("Jl. Sudirman", "Padang");
        Order order = new Order("ORD-A1", alamat);
        order.add(buku, 1);

        OrderCalculator regularCalc = new OrderCalculator(new RegularRate(NimParams.ratePerKg()));
        OrderCalculator sameDayCalc = new OrderCalculator(new SameDayRate());

        Bill regularBill = regularCalc.calculate(order, new NoDiscount());
        Bill sameDayBill = sameDayCalc.calculate(order, new NoDiscount());

        System.out.println("Regular shipping : " + regularBill.shipping() + ", total: " + regularBill.total());
        System.out.println("SameDay shipping : " + sameDayBill.shipping() + ", total: " + sameDayBill.total());
    }
}