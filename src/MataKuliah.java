
public class MataKuliah {

    // Atribut mata kuliah
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String penawaran;

    // Status kelulusan mahasiswa
    private boolean lulus;

    // Daftar mata kuliah prasyarat
    private SinglyLinkedList<MataKuliah> daftarPrasyarat;


    // Constructor
    public MataKuliah(
        String kode,
        String nama,
        int sks,
        int semester,
        String penawaran
    ) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.penawaran = penawaran;

        this.lulus = false;

        this.daftarPrasyarat =
            new SinglyLinkedList<>();
    }


    // Getter dan Setter Kode
    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }


    // Getter dan Setter Nama
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }


    // Getter dan Setter SKS
    public int getSks() {
        return sks;
    }

    public void setSks(int sks) {
        this.sks = sks;
    }


    // Getter dan Setter Semester
    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }


    // Getter dan Setter Penawaran
    public String getPenawaran() {
        return penawaran;
    }

    public void setPenawaran(String penawaran) {
        this.penawaran = penawaran;
    }


    // Getter dan Setter Status Kelulusan
    public boolean isLulus() {
        return lulus;
    }

    public void setLulus(boolean lulus) {
        this.lulus = lulus;
    }


    // Mengambil daftar prasyarat
    public SinglyLinkedList<MataKuliah>
        getDaftarPrasyarat() {

        return daftarPrasyarat;
    }


    // Menambahkan mata kuliah prasyarat
    public void tambahPrasyarat(MataKuliah mk) {
        daftarPrasyarat.addLast(mk);
    }


    // Menampilkan informasi mata kuliah
    @Override
    public String toString() {
        return kode + " - " + nama
            + " (" + sks + " SKS)";
    }
}