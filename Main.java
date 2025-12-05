public class Main {
    public static void main(String[] args) {

        HamimLogicMethod logic = new HamimLogicMethod();

        System.out.println("=== SISTEM KASIR KELOMPOK ===");
        logic.prosesBelanja();

        KevinOutput.cetakStruk(logic);
    }
}
