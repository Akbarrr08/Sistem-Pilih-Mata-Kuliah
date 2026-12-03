import java.io.*;

public class Main {
    public static void main(String[] args) {
        Graph g = new Graph();

        try (BufferedReader matkul = new BufferedReader(new FileReader("data/matakuliah.csv"));
            BufferedReader prasyarat = new BufferedReader(new FileReader("data/prasyarat.csv"));
            BufferedReader m = new BufferedReader(new FileReader("data/mhs_01.txt"));
            BufferedReader m2 = new BufferedReader(new FileReader("data/mhs_02.txt"));
            BufferedReader m3 = new BufferedReader(new FileReader("data/mhs_03.txt"))) {

                // Membaca semua MK
                String baca;
                matkul.readLine(); // baca header
                while ((baca = matkul.readLine())  != null) {
                    String[] data = baca.split(";");
                    String kode = data[0];
                    String Nama = data[1];
                    int sks = Integer.parseInt(data[2]);
                    int semester = Integer.parseInt(data[3]);
                    String periode = data[4];

                    MataKuliah mk = new MataKuliah(kode, Nama, sks, semester, periode);
                    g.tambahMK(mk);
                }
                matkul.close();

                // Mengatur prasyarat
                prasyarat.readLine(); // baca header
                while ((baca = prasyarat.readLine()) != null) {
                    String[] data = baca.split(";");
                    String kodePrasyarat = data[0];
                    String kodeMkTujuan = data[1];

                    g.tambahPrasyarat(kodePrasyarat, kodeMkTujuan);
                }
                prasyarat.close();

                //Mengambil informasi mahasiswa
                //Mahasiswa pertama
                String smtMhs1 = bacaSemesterMahasiswa(m);
                String[] lulusMhs1 = bacaMkLulus(m);

                //Mahasiswa kedua
                String smtMhs2 = bacaSemesterMahasiswa(m2);
                String[] lulusMhs2 = bacaMkLulus(m2);

                //Mahasiswa ketiga
                String smtMhs3 = bacaSemesterMahasiswa(m3);
                String[] lulusMhs3 = bacaMkLulus(m3);

                // cek aja
                System.out.print("Mahasiswa 1: ");
                System.out.println(smtMhs1);
                for (String s : lulusMhs1) {
                    System.out.print(s + " ");
                }
                System.out.println();

                System.out.print("Mahasiswa 2: ");
                System.out.println(smtMhs2);
                for (String s : lulusMhs2) {
                    System.out.print(s + " ");
                }
                System.out.println();

                System.out.print("Mahasiswa 3: ");
                System.out.println(smtMhs3);
                for (String s : lulusMhs3) {
                    System.out.print(s + " ");
                }
                
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public static String bacaSemesterMahasiswa(BufferedReader input) throws Exception {
        //membaca semester berikut
        String baris1 = input.readLine();    
        String[] buang = baris1.split("=");
        String semesterBerikut = buang[1];

        return semesterBerikut;
    }

    public static String[] bacaMkLulus(BufferedReader input) throws Exception {
        //ambil mk lulus
        String baris2 = input.readLine();
        String[] buang = baris2.split("=");
        String totalMK = buang[1];
        String[] mkLulus = totalMK.split(",");

        return mkLulus;
    }
}
