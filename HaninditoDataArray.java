public class HaninditoDataArray {

    public static Object[][] dataBarang = {
            {1, "Air Mineral", 5000},
            {2, "Roti", 8000},
            {3, "Mie Instan", 3000},
            {4, "Kopi Sachet", 2000},
            {5, "Gula 1kg", 14000},
            {6, "Minyak Goreng", 17000},
            {7, "Snack Ringan", 6000},
            {8, "Telur (isi 6)", 12000},
            {9, "Teh Celup", 4000},
            {10, "Susu Kotak", 9000},
            {11, "Deterjen", 15000},
            {12, "Sabun Mandi", 5000},
            {13, "Shampoo", 7000},
            {14, "Pasta Gigi", 9000},
            {15, "Tisu", 3000}
    };

    public static int getHarga(int index) {
        for (Object[] barang : dataBarang) {
            if ((int) barang[0] == index) {
                return (int) barang[2];
            }
        }
        return -1;
    }

    public static String getNama(int index) {
        for (Object[] barang : dataBarang) {
            if ((int) barang[0] == index) {
                return (String) barang[1];
            }
        }
        return "";
    }

    public static void tampilkanBarang() {
        System.out.println("\n=== Daftar Barang ===");
        for (Object[] barang : dataBarang) {
            System.out.printf("%2d. %-14s Rp%6d\n",
                    barang[0], barang[1], barang[2]);
        }
    }
}
