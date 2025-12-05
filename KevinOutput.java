import java.util.Scanner;

public class KevinOutput {

    public static void cetakStruk(HamimLogicMethod logic) {
        Scanner sc = new Scanner(System.in);

        int total = logic.hitungTotal();
        double ppn = logic.hitungPPN(total);
        double totalAkhir = total + ppn;

        System.out.println("\n\n======================================");
        System.out.println("            TOKO SEMOGA JAYA");
        System.out.println("       Jl. Mawar No. 17, Indonesia");
        System.out.println("======================================");
        System.out.println("Nama Barang        Qty     Subtotal");
        System.out.println("--------------------------------------");

        for (int i = 0; i < logic.namaList.size(); i++) {
            System.out.printf("%-18s %3d   Rp%-10d\n",
                    logic.namaList.get(i),
                    logic.qtyList.get(i),
                    logic.subTotalList.get(i));
        }

        System.out.println("--------------------------------------");
        System.out.printf("Subtotal                 : Rp%d\n", total);
        System.out.printf("PPN 10%%                 : Rp%.0f\n", ppn);
        System.out.printf("TOTAL                   : Rp%.0f\n", totalAkhir);
        System.out.println("--------------------------------------");

        System.out.print("Uang dibayar            : Rp");
        double bayar = sc.nextDouble();

        double kembalian = bayar - totalAkhir;

        System.out.printf("Kembalian               : Rp%.0f\n", kembalian);

        System.out.println("======================================");
        System.out.println("        Terima Kasih Telah Belanja!");
        System.out.println("======================================");
    }
}
