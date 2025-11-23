import java.util.ArrayList;
import java.util.List;

public class modul6_Perpustakaan {
    private String nama;
    private List<modul6_Buku> buku;
    
    public modul6_Perpustakaan(String nama) {
        this.nama = nama;
        this.buku = new ArrayList<>();
    }
    
    public void tambahBuku(modul6_Buku buku) {
        this.buku.add(buku);
    }
    
    public void tampilkanSemua() {
        System.out.println("PERPUSTAKAAN " + nama);
        System.out.println("Total Buku: " + buku.size());
        System.out.println("======================");
        
        for (modul6_Buku b : buku) {
            b.tampilkanInfo();
        }
    }
    
    public void tampilkanByKategori(String kategori) {
        System.out.println("\nKATEGORI: " + kategori);
        for (modul6_Buku b : buku) {
            if (b.getKategori().equalsIgnoreCase(kategori)) {
                b.tampilkanInfo();
            }
        }
    }
}