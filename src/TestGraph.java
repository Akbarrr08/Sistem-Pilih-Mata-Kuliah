
public class TestGraph {

    public static void main(String[] args) {

        // Membuat Graph
        Graph graph = new Graph();

        // Membuat objek mata kuliah
        MataKuliah kal = new MataKuliah(
            "KAL", "Kalkulus", 2, 1, "Ganjil"
        );

        MataKuliah al = new MataKuliah(
            "AL", "Aljabar Linear", 2, 2, "Genap"
        );

        MataKuliah ka = new MataKuliah(
            "KA", "Kecerdasan Artifisial", 3, 3, "Ganjil"
        );


        // Memasukkan mata kuliah ke Graph
        System.out.println("=== TAMBAH MATA KULIAH ===");

        System.out.println("KAL: " + graph.tambahMK(kal));
        System.out.println("AL: " + graph.tambahMK(al));
        System.out.println("KA: " + graph.tambahMK(ka));


        // Menguji pencarian
        System.out.println("\n=== CARI MATA KULIAH ===");

        MataKuliah hasil = graph.cariMK("AL");

        if (hasil != null) {
            System.out.println("Ditemukan: " + hasil);
        } else {
            System.out.println("Tidak ditemukan.");
        }


        // Menguji penambahan prasyarat
        System.out.println("\n=== TAMBAH PRASYARAT ===");

        System.out.println(
            "KAL -> AL: " +
            graph.tambahPrasyarat("KAL", "AL")
        );

        System.out.println(
            "AL -> KA: " +
            graph.tambahPrasyarat("AL", "KA")
        );


        // Menguji duplikasi relasi
        System.out.println(
            "KAL -> AL lagi: " +
            graph.tambahPrasyarat("KAL", "AL")
        );


        // Menampilkan Graph
        System.out.println("\n=== ISI GRAPH ===");

        graph.tampilkanGraph();
    }
}
