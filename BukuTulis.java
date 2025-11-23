public class BukuTulis {
    // Atribut (Karakteristik)
    private int jumlahLembar;
    private int halamanTerisi;
    private int kataPerHari;
    private int kataPerHalaman;
    
    // Constructor
    public BukuTulis(int jumlahLembar, int kataPerHari, int kataPerHalaman) {
        this.jumlahLembar = jumlahLembar;
        this.kataPerHari = kataPerHari;
        this.kataPerHalaman = kataPerHalaman;
        this.halamanTerisi = 0;
    }
    // Constructor default untuk kasus soal
    public BukuTulis() {
        this.jumlahLembar = 50;        
        this.kataPerHari = 100;        
        this.kataPerHalaman = 200;     
        this.halamanTerisi = 0;
    }
    // Method untuk menulis sehari
    public void tulisHarian() {
        double halamanHariIni = (double) kataPerHari / kataPerHalaman;
        halamanTerisi += halamanHariIni;
        
        System.out.println("Hari ini menulis " + kataPerHari + " kata (" + halamanHariIni + " halaman)");
        System.out.println("Total halaman terisi: " + halamanTerisi + " dari " + getTotalHalaman() + " halaman");
    }
    // Method untuk menghitung lama sampai buku habis
    public int hitungLamaHabis() {
        double halamanPerHari = (double) kataPerHari / kataPerHalaman;
        double totalHari = getTotalHalaman() / halamanPerHari;
        return (int) Math.ceil(totalHari);  // Pembulatan ke atas
    }
    // Method untuk mendapatkan sisa halaman
    public int getSisaHalaman() {
        return getTotalHalaman() - (int) halamanTerisi;
    }
    // Method untuk mendapatkan total halaman (lembar × 2)
    public int getTotalHalaman() {
        return jumlahLembar * 2;
    }
    // Method untuk menampilkan informasi
    public void displayInfo() {
        System.out.println("\n=== INFORMASI BUKU TULIS ===");
        System.out.println("Jumlah lembar: " + jumlahLembar);
        System.out.println("Total halaman: " + getTotalHalaman());
        System.out.println("Kata per hari: " + kataPerHari);
        System.out.println("Kata per halaman: " + kataPerHalaman);
        System.out.println("Halaman terisi: " + halamanTerisi);
        System.out.println("Sisa halaman: " + getSisaHalaman());
        System.out.println("Perkiraan lama habis: " + hitungLamaHabis() + " hari");
        System.out.println("Halaman per hari: " + ((double) kataPerHari / kataPerHalaman));
    }
}