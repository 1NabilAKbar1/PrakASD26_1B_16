package P3.Tugas1;

public class DataDosen17 {
    public void dataSemuaDosen(Dosen17[] arrayOfDosen) {
        System.out.println("\n======= DATA SEMUA DOSEN =======");
        int i = 1;
        for (Dosen17 dsn : arrayOfDosen) {
            System.out.println("Data Dosen ke-" + i);
            System.out.println("Kode          : " + dsn.kode);
            System.out.println("Nama          : " + dsn.nama);
            System.out.println("Jenis Kelamin : " + (dsn.jenisKelamin ? "Pria" : "Wanita"));
            System.out.println("Usia          : " + dsn.usia);
            System.out.println("--------------------------------");
            i++;
        }
        
    }
    public void jumlahDosenPerJenisKelamin(Dosen17[] arrayOfDosen) {
        int pria = 0, wanita = 0;
        for (Dosen17 dsn : arrayOfDosen) {
            if (dsn.jenisKelamin) pria++;
            else wanita++;
        }
        System.out.println("\n======= JUMLAH DOSEN PER JENIS KELAMIN =======");
        System.out.println("Pria   : " + pria);
        System.out.println("Wanita : " + wanita);
    }
    public void rerataUsiaDosenPerJenisKelamin(Dosen17[] arrayOfDosen) {
        int totalUsiaPria = 0, totalUsiaWanita = 0;
        int jmlPria = 0, jmlWanita = 0;

        for (Dosen17 dsn : arrayOfDosen) {
            if (dsn.jenisKelamin) {
                totalUsiaPria += dsn.usia;
                jmlPria++;
            } else {
                totalUsiaWanita += dsn.usia;
                jmlWanita++;
            }
        }
        System.out.println("\n======= RATA-RATA USIA DOSEN PER JENIS KELAMIN =======");
        System.out.println("Rata-rata Usia Pria   : " + (jmlPria > 0 ? (double) totalUsiaPria / jmlPria : 0));
        System.out.println("Rata-rata Usia Wanita : " + (jmlWanita > 0 ? (double) totalUsiaWanita / jmlWanita : 0));
    }
    public void infoDosenPalingTua(Dosen17[] arrayOfDosen) {
        Dosen17 palingTua = arrayOfDosen[0];
        for (Dosen17 dsn : arrayOfDosen) {
            if (dsn.usia > palingTua.usia) {
                palingTua = dsn;
            }
        }
        System.out.println("\n======= DOSEN PALING TUA =======");
        System.out.println("Kode          : " + palingTua.kode);
        System.out.println("Nama          : " + palingTua.nama);
        System.out.println("Jenis Kelamin : " + (palingTua.jenisKelamin ? "Pria" : "Wanita"));
        System.out.println("Usia          : " + palingTua.usia);
    }
    public void infoDosenPalingMuda(Dosen17[] arrayOfDosen) {
        Dosen17 palingMuda = arrayOfDosen[0];
        for (Dosen17 dsn : arrayOfDosen) {
            if (dsn.usia < palingMuda.usia) {
                palingMuda = dsn;
            }
        }
        System.out.println("\n======= DOSEN PALING MUDA =======");
        System.out.println("Kode          : " + palingMuda.kode);
        System.out.println("Nama          : " + palingMuda.nama);
        System.out.println("Jenis Kelamin : " + (palingMuda.jenisKelamin ? "Pria" : "Wanita"));
        System.out.println("Usia          : " + palingMuda.usia);
    }
}
