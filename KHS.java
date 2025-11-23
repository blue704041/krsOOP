import java.util.Scanner;

public class KHS {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String nama = in.nextLine();
        String semester = in.nextLine();
        int tahun = in.nextInt();
        double tugas = in.nextDouble();
        double kuis = in.nextDouble();
        double ujian = in.nextDouble();

        double nilaiAkhir = (tugas + kuis + ujian) / 3;
        String huruf = getHuruf(nilaiAkhir);

        System.out.println("KHS Mahasiswa: " + nama);
        System.out.println("Semester: " + semester);
        System.out.println("Tahun: " + tahun);
        System.out.println("==============================");
        System.out.println("Nilai Tugas : " + tugas);
        System.out.println("Nilai Kuis  : " + kuis);
        System.out.println("Nilai Ujian : " + ujian);
        System.out.println("==============================");
        System.out.println("Nilai Akhir : " + nilaiAkhir + " (" + huruf + ")");
    }

    static String getHuruf(double x) {
        if (x > 80) return "A";
        else if (x > 75) return "B+";
        else if (x > 65) return "B";
        else if (x > 60) return "C+";
        else if (x > 50) return "C";
        else if (x > 45) return "D+";
        else if (x > 35) return "D";
        else return "E";
    }
}
