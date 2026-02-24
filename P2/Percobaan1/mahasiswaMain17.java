package P2.Percobaan1;

public class mahasiswaMain17 {
    public static void main(String[] args) {
        // mahasiswa17 mhs1 = new mahasiswa17();
        // mhs1.nama = "Muhammad Nabil Akbar";
        // mhs1.nim = "254107020017";
        // mhs1.kelas = "TI 1A";
        // mhs1.ipk = 3.70;

        // mhs1.tampilkanInformasi();
        // mhs1.ubahKelas("TI 1B");
        // mhs1.updateIpk(3.75);
        // mhs1.tampilkanInformasi();

        mahasiswa17 mhs2 = new mahasiswa17("Anisa Nabila", "2141720160", 3.25, "TI 2L");
        mhs2.updateIpk(3.30);
        mhs2.tampilkanInformasi();

        mahasiswa17 mhsNabil = new mahasiswa17("Muhammad Nabil Akbar", "254107020017", 3.70, "TI 1B");
        mhsNabil.updateIpk(3.75);
        mhsNabil.tampilkanInformasi();
    }
}
