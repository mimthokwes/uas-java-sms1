import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HamimLogicMethod {

    Scanner sc = new Scanner(System.in);

    public List<String> namaList = new ArrayList<>();
    public List<Integer> qtyList = new ArrayList<>();
    public List<Integer> subTotalList = new ArrayList<>();

    public void prosesBelanja() {
        HaninditoDataArray.tampilkanBarang();

        while (true) {
            System.out.print("\nMasukkan nomor barang (atau ketik 'stop'): ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("stop")) break;

            int index;
            try {
                index = Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println("Input tidak valid!");
                continue;
            }

            int harga = HaninditoDataArray.getHarga(index);
            String nama = HaninditoDataArray.getNama(index);

            if (harga == -1) {
                System.out.println("Barang tidak ditemukan!");
                continue;
            }

            System.out.print("Jumlah yang dibeli: ");
            int qty = Integer.parseInt(sc.nextLine());

            int subTotal = harga * qty;

            namaList.add(nama);
            qtyList.add(qty);
            subTotalList.add(subTotal);

            System.out.println("Ditambahkan: " + nama + " x" + qty + " = Rp" + subTotal);
        }
    }

    public int hitungTotal() {
        int total = 0;
        for (int s : subTotalList) total += s;
        return total;
    }

    public double hitungPPN(int total) {
        return total * 0.10;
    }
}
