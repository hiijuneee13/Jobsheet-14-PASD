public class Mahasiswa {
    // Atribut sesuai class diagram
    String nim;
    String nama;
    String kelas;
    double ipk;

    // Konstruktor default
    public Mahasiswa() {}

    // Konstruktor berparameter sesuai class diagram
    public Mahasiswa(String nim, String nama, String kelas, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
        this.ipk = ipk;
    }

    // Method tampilInformasi sesuai format output verifikasi PDF
    public void tampilInformasi() {
        System.out.println("NIM: " + this.nim + " " +
            "Nama: " + this.nama + " " +
            "Kelas: " + this.kelas + " " +
            "IPK: " + this.ipk);
    }
}
