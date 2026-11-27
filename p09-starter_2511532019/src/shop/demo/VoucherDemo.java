package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {
    public static void main(String[] args) {
        Voucher sah = new Voucher.Builder("POTONGAN15", 15)
                .minimumPurchase(50_000)
                .description("Potongan 15% untuk belanja minimal 50rb")
                .build();
        System.out.println("Sah: " + sah.getCode() + " (" + sah.getPercent() + "%)");

        try {
            Voucher tidakSah = new Voucher.Builder("PROMO88", 99)
                    .build();
            System.out.println("Tidak sah lolos: " + tidakSah.getCode());
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
    }
}