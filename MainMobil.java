import java.util.Scanner;

public class MainMobil {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PROGRAM DATA MOBIL ===");
        System.out.println();
        
        // Input data mobil
        System.out.println("INPUT DATA MOBIL");
        System.out.println("----------------");
        Mobil mobil = new Mobil();
        
        System.out.print("Masukkan merk mobil : ");
        mobil.setManufaktur(scanner.nextLine());
        
        System.out.print("Masukkan nomor plat : ");
        mobil.setNoPlat(scanner.nextLine());
        
        System.out.print("Masukkan warna mobil : ");
        mobil.setWarna(scanner.nextLine());
        
        System.out.print("Masukkan kecepatan (km/h) : ");
        mobil.setKecepatan(scanner.nextInt());
        
        System.out.print("Masukkan waktu tempuh (jam) : ");
        mobil.setWaktu(scanner.nextDouble());
        scanner.nextLine(); // membersihkan buffer
        
        System.out.println();
        System.out.println("HASIL DATA MOBIL:");
        System.out.println("=================");
        mobil.displayMessage();
        
        // Demo method hitungJarak secara langsung
        System.out.println();
        System.out.println("INFORMASI TAMBAHAN:");
        System.out.println("Jarak tempuh (dari method): " + mobil.hitungJarak() + " km");
        
        scanner.close();
    }
}