import java.util.Scanner;

class Mahasiswa {
    private String nama;
    private double saldo;

    Mahasiswa(String nama, double saldo) {
        this.nama = nama;
        this.saldo = saldo;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setor(double jumlah) {
        saldo += jumlah;
    }
}

class Koperasi {
    private Mahasiswa[] daftar;

    public Koperasi() {
        daftar = new Mahasiswa[6];
        daftar[0] = new Mahasiswa("Andi", 50000);
        daftar[1] = new Mahasiswa("Budi", 60000);
        daftar[2] = new Mahasiswa("Caca", 70000);
        daftar[3] = new Mahasiswa("Deni", 80000);
        daftar[4] = new Mahasiswa("Eka", 90000);
        daftar[5] = new Mahasiswa("Fani", 100000);
    }

    public void tampilkanDaftar() {
        System.out.println("=== Daftar Mahasiswa ===");
        for (int i = 0; i < daftar.length; i++) {
            System.out.println((i + 1) + ". " + daftar[i].getNama() +
                               " - Saldo: Rp " + daftar[i].getSaldo());
        }
    }

    public void setorSaldo(int pilihan, double jumlah) {
        if (pilihan < 1 || pilihan > daftar.length) {
            System.out.println(" Pilihan tidak tersedia!");
            return;
        }

        Mahasiswa dipilih = daftar[pilihan - 1];
        dipilih.setor(jumlah);

        System.out.println("" + dipilih.getNama() + " menyetor Rp " + jumlah);
        System.out.println("Saldo baru: Rp " + dipilih.getSaldo());
    }
}

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Koperasi koperasi = new Koperasi();

        koperasi.tampilkanDaftar();

        System.out.print("Pilih nomor mahasiswa untuk setor saldo: ");
        int pilihan = scanner.nextInt();

        System.out.print("Masukkan jumlah setor: ");
        double jumlah = scanner.nextDouble();

        koperasi.setorSaldo(pilihan, jumlah);

        System.out.println("\n Data setelah setor:");
        koperasi.tampilkanDaftar();

        scanner.close();
    }
}
