import java.util.Scanner;

public class TugasAlgoritima {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Input Golongan dan Jam Lembur
        System.out.print("Masukkan Golongan (A/B/C): ");
        char golongan = input.next().toUpperCase().charAt(0);

        System.out.print("Masukkan Jumlah Jam Lembur: ");
        int jamLembur = input.nextInt();

        long gajiPokok = 0;
        double persenLembur = 0;

        // 2. Menentukan Gaji Pokok berdasarkan Golongan
        if (golongan == 'A') {
            gajiPokok = 5000000;
        } else if (golongan == 'B') {
            gajiPokok = 6500000;
        } else if (golongan == 'C') {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid!");
            return; // Menghentikan program jika golongan salah
        }

        // 3. Menentukan Persentase Lembur
        if (jamLembur == 1) {
            persenLembur = 0.30;
        } else if (jamLembur == 2) {
            persenLembur = 0.32;
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36;
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;
        } else {
            persenLembur = 0; // Jika tidak lembur atau input minus
        }

        // 4. Menghitung Gaji Lembur dan Total Penghasilan
        double gajiLembur = gajiPokok * persenLembur;
        double totalPenghasilan = gajiPokok + gajiLembur;

        // 5. Output Hasil
        System.out.println("\n--- Rincian Penghasilan ---");
        System.out.println("Gaji Pokok       : Rp " + gajiPokok);
        System.out.println("Gaji Lembur      : Rp " + (long)gajiLembur);
        System.out.println("Total Penghasilan: Rp " + (long)totalPenghasilan);

        input.close();
    }
}