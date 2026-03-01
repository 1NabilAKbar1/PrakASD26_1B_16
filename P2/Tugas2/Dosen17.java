package P2.Tugas2;

public class Dosen17 {
    String idDosen;
    String nama;
    boolean statusAktif;
    int tahunBergabung;
    String bidangKeahlian;

    public Dosen17() {
    }

    public Dosen17(String idDosen, String nama, boolean statusAktif, int tahunBergabung, String bidangKeahlian) {
        this.idDosen = idDosen;
        this.nama = nama;
        this.statusAktif = statusAktif;
        this.tahunBergabung = tahunBergabung;
        this.bidangKeahlian = bidangKeahlian;
    }


    void tampilkanInformasi() {
        System.out.println("ID Dosen          : " +idDosen);
        System.out.println("Nama Dosen        : " +nama);
        System.out.println("Status Aktif      : " +(statusAktif ? "Aktif" : "Tidak Aktif"));
        System.out.println("Tahun Bergabung   : " +tahunBergabung);
        System.out.println("Bidang Keahlian   : " +bidangKeahlian);
        System.out.println();
    }

    void setStatusAktif(boolean status) {
        statusAktif = status;
        System.out.println("Status dosen berhasil diubah menjadi " +(statusAktif ? "Aktif" : "Tidak Aktif"));
    }

    int hitungMasaKerja (int tahunSekarang) {
        int masaKerja = tahunSekarang - tahunBergabung;
        return masaKerja;
    }

    void ubahKeahlian (String bidang) {
        bidangKeahlian =bidang;
        System.out.println("Bidang keahlian berhasil diubah menjadi " +bidangKeahlian);
    }
}
