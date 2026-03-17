package P5.Tugas;

public class Mahasiswa {
    String nama;
    String nim;
    int tahunMasuk;
    int uts;
    int uas;

    Mahasiswa(String nama, String nim, int tahunMasuk, int uts, int uas) {
        this.nama = nama;
        this.nim = nim;
        this.tahunMasuk = tahunMasuk;
        this.uts = uts;
        this.uas = uas;
    }

    static int maxUTS(Mahasiswa arr[], int l, int r) {
        if (l == r) {
            return arr[l].uts;
        }
        int mid = (l + r) / 2;
        int left = maxUTS(arr, l, mid);
        int right = maxUTS(arr, mid + 1, r);

        if (left > right) {
            return left;
        } else {
            return right;
        }
    }

    static int minUTS(Mahasiswa arr[], int l, int r) {
        if (l == r) {
            return arr[l].uts;
        }
        int mid = (l + r) / 2;
        int left = minUTS(arr, l, mid);
        int right = minUTS(arr, mid + 1, r);

        if (left < right) {
            return left;
        } else {
            return right;
        }
    }
    static double rataUAS(Mahasiswa arr[]) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i].uas;
        }
        return (double) total / arr.length;
    }
}
