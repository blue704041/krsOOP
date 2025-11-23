import java.util.ArrayList;
import java.util.List;

public class modul6_Buku {
    private String judul;
    private String kategori;
    private int tahun;
    private List<modul6_Penulis> penulis;
    
    public modul6_Buku(String judul, String kategori, int tahun) {
        this.judul = judul;
        this.kategori = kategori;
        this.tahun = tahun;
        this.penulis = new ArrayList<>();
    }
    
    public void tambahPenulis(modul6_Penulis penulis) {
        this.penulis.add(penulis);
    }
    
    public String getKategori() {
        return kategori;
    }
    
    public void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Kategori: " + kategori);
        System.out.println("Tahun: " + tahun);
        System.out.print("Penulis: ");
        for (int i = 0; i < penulis.size(); i++) {
            System.out.print(penulis.get(i).getNama());
            if (i < penulis.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\n---");
    }
}