
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestGraphData {

    public static void main(String[] args) {

        Graph graph = new Graph();

        int jumlahMK = 0;
        int jumlahPrasyarat = 0;

        try {

            // =================================
            // 1. MEMBACA DATA MATA KULIAH
            // =================================

            BufferedReader brMK = new BufferedReader(
                new FileReader("../data/matakuliah.csv")
            );

            String baris;

            // Melewati header CSV
            brMK.readLine();

            while ((baris = brMK.readLine()) != null) {

                if (baris.trim().isEmpty()) {
                    continue;
                }

                String[] data = baris.split(";");

                String kode = data[0].trim();
                String nama = data[1].trim();
                int sks = Integer.parseInt(data[2].trim());
                int semester = Integer.parseInt(data[3].trim());
                String penawaran = data[4].trim();

                MataKuliah mk = new MataKuliah(
                    kode,
                    nama,
                    sks,
                    semester,
                    penawaran
                );

                if (graph.tambahMK(mk)) {
                    jumlahMK++;
                } else {
                    System.out.println(
                        "Gagal menambahkan MK: " + kode
                    );
                }
            }

            brMK.close();


            // =================================
            // 2. MEMBACA DATA PRASYARAT
            // =================================

            BufferedReader brPrasyarat =
                new BufferedReader(
                    new FileReader("../data/prasyarat.csv")
                );

            // Melewati header CSV
            brPrasyarat.readLine();

            while ((baris = brPrasyarat.readLine()) != null) {

                if (baris.trim().isEmpty()) {
                    continue;
                }

                String[] data = baris.split(";");

                String kodePrasyarat = data[0].trim();
                String kodeTujuan = data[1].trim();

                if (graph.tambahPrasyarat(
                    kodePrasyarat,
                    kodeTujuan
                )) {
                    jumlahPrasyarat++;
                } else {
                    System.out.println(
                        "Gagal membuat relasi: "
                        + kodePrasyarat + " -> " + kodeTujuan
                    );
                }
            }

            brPrasyarat.close();


            // =================================
            // 3. MENAMPILKAN HASIL PENGUJIAN
            // =================================

            System.out.println(
                "\n===== HASIL PENGUJIAN GRAPH ====="
            );

            System.out.println(
                "Jumlah MK berhasil ditambahkan: "
                + jumlahMK
            );

            System.out.println(
                "Jumlah vertex dalam Graph: "
                + graph.getDaftarMK().size()
            );

            System.out.println(
                "Jumlah relasi prasyarat berhasil: "
                + jumlahPrasyarat
            );

            System.out.println(
                "\n===== DAFTAR GRAPH ====="
            );

            graph.tampilkanGraph();

        } catch (IOException e) {

            System.out.println(
                "Terjadi kesalahan membaca file: "
                + e.getMessage()
            );

        } catch (NumberFormatException e) {

            System.out.println(
                "Format angka dalam CSV tidak valid: "
                + e.getMessage()
            );
        }
    }
}
