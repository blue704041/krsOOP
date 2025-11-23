import java.util.Scanner;

public class MainBukuTulis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PROGRAM BUKU TULIS MAHASISWA ===");
        
        // Buat objek buku tulis dengan data dari soal
        BukuTulis buku = new BukuTulis();
        
        // Tampilkan informasi awal
        buku.displayInfo();
        
        System.out.println("\n=== SIMULASI MENULIS ===");
        
        // Simulasi menulis selama beberapa hari
        System.out.print("Ingin simulasi berapa hari? ");
        int hariSimulasi = scanner.nextInt();
        
        for (int hari = 1; hari <= hariSimulasi; hari++) {
            System.out.println("\n--- Hari ke-" + hari + " ---");
            buku.tulisHarian();
            
            if (buku.getSisaHalaman() <= 0) {
                System.out.println(" BUKU SUDAH HABIS TERISI! cihuy ");
                break;
            }
        }
        
        // Tampilkan hasil akhir
        System.out.println("\n=== HASIL AKHIR ===");
        buku.displayInfo();
        
        // Perhitungan manual sesuai soal
        System.out.println("\n=== PERHITUNMAN MANUAL (SOAL) ===");
        System.out.println("Total halaman: 50 lembar × 2 = 100 halaman");
        System.out.println("Halaman per hari: 100 kata ÷ 200 kata/halaman = 0.5 halaman/hari");
        System.out.println("Lama habis: 100 halaman ÷ 0.5 halaman/hari = 200 hari");
        
        scanner.close();
    }
}