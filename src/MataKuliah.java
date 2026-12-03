public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String periode;
    private boolean lulus;

    // Daftar mata kuliah prasyarat
    private SinglyLinkedList<MataKuliah> daftarPrasyarat;

    public MataKuliah(String kode, String nama, int sks, int semester, String periode) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.periode = periode;

        this.lulus = false;

        this.daftarPrasyarat = new SinglyLinkedList<>();
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getSks() {
        return sks;
    }

    public void setSks(int sks) {
        this.sks = sks;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getPeriode() {
        return periode;
    }

    public void setPeriode(String periode) {
        this.periode = periode;
    }

    public boolean isLulus() {
        return lulus;
    }

    public void setLulus(boolean lulus) {
        this.lulus = lulus;
    }

    public SinglyLinkedList<MataKuliah> getDaftarPrasyarat() {
        return daftarPrasyarat;
    }


    // Menambahkan mata kuliah prasyarat
    public void tambahPrasyarat(MataKuliah mk) {
        daftarPrasyarat.addLast(mk);
    }


    // Menampilkan informasi mata kuliah
    @Override
    public String toString() {
        return kode + " - " + nama + " (" + sks + " SKS)";
    }
}