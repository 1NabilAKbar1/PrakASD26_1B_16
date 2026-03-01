package P2.Tugas2;

public class DosenMain17 {
    public static void main(String[] args) {
        Dosen17 d1 = new Dosen17();
        d1.idDosen = "MMH";
        d1.nama = "Mamluatul Hani'ah";
        d1.statusAktif = false;
        d1.tahunBergabung = 2015;
        d1.bidangKeahlian = "Dasar Pemrograman";

        Dosen17 d2 = new Dosen17("ENH", "Elok Nur Hamdana", true, 2012, "Critical Thingking & Problem");
        System.out.println("=== Data Dosen 1 ===" );
        d1.tampilkanInformasi();

        System.out.println("=== Data Dosen 2 ===");
        d2.tampilkanInformasi();

        d1.setStatusAktif(true);
        d1.ubahKeahlian("Algoritma & Struktur Data");
        System.out.println("Masa kerja d1: " + d1.hitungMasaKerja(2025) + " tahun");
        d1.tampilkanInformasi();

        d2.setStatusAktif(false);
        d2.ubahKeahlian("Basis Data");
        System.out.println("Masa kerja d2: " + d2.hitungMasaKerja(2025) + " tahun");
        d2.tampilkanInformasi();
    }
}
