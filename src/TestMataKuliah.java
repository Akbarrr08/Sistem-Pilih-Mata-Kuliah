
public class TestMataKuliah {

    public static void main(String[] args) {

        // Membuat objek mata kuliah
        MataKuliah kal = new MataKuliah(
            "KAL",
            "Kalkulus",
            2,
            1,
            "Ganjil"
        );

        MataKuliah al = new MataKuliah(
            "AL",
            "Aljabar Linear",
            2,
            2,
            "Genap"
        );

        // Menambahkan prasyarat AL
        al.tambahPrasyarat(kal);

        // Menampilkan informasi mata kuliah
        System.out.println("MATA KULIAH");
        System.out.println(kal);
        System.out.println(al);

        // Memeriksa daftar prasyarat
        System.out.println("\nPRASYARAT AL:");

        al.getDaftarPrasyarat().display();

        // Memeriksa status kelulusan
        System.out.println("\nSTATUS KELULUSAN:");
        System.out.println("KAL: " + kal.isLulus());

        kal.setLulus(true);

        System.out.println(
            "KAL setelah lulus: " + kal.isLulus()
        );
    }
}
