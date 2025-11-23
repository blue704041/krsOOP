public class Mobil {
    private String noPlat;
    private String warna;
    private String manufaktur;
    private int kecepatan;  // dalam km/h
    private double kecepatanMs;  // dalam m/s
    private double waktu;  // dalam jam
    private double waktuDalamSekon;  // dalam sekon
    
    public void setNoPlat(String s) {
        noPlat = s;
    }
    
    public void setWarna(String s) {
        warna = s;
    }
    
    public void setManufaktur(String s) {
        manufaktur = s;
    }
    
    // Method private untuk mengubah km/h ke m/s
    private double ubahKecepatan(int kmPerJam) {
        return kmPerJam * 1000.0 / 3600.0;
    }
    
    public void setKecepatan(int i) {
        kecepatan = i;
        kecepatanMs = ubahKecepatan(i);
    }
    
    // Method private untuk mengubah jam ke sekon
    private double ubahSekon(double jam) {
        return jam * 3600;
    }
    
    public void setWaktu(double jam) {
        waktu = jam;
        waktuDalamSekon = ubahSekon(jam);
    }
    
    // Method untuk menghitung jarak dalam km
    public double hitungJarak() {
        return kecepatan * waktu;  // jarak dalam km
    }
    
    // Method untuk mengubah jarak dari km ke meter
    private double jarakDalamMeter() {
        return hitungJarak() * 1000;  // km → meter
    }
    
    public void displayMessage() {
        double jarakKm = hitungJarak();
        double jarakMeter = jarakDalamMeter();
        
        System.out.println("Mobil Anda adalah bermerek " + manufaktur);
        System.out.println("mempunyai nomor plat " + noPlat);
        System.out.println("serta memiliki warna " + warna);
        System.out.println("dan mampu menempuh kecepatan " + kecepatan + " km/h");
        System.out.println("Kecepatan dalam m/s: " + kecepatanMs + " m/s");
        System.out.println("Waktu tempuh: " + waktu + " jam");
        System.out.println("Waktu dalam sekon: " + waktuDalamSekon + " s");
        System.out.println("Jarak yang dapat ditempuh: " + jarakKm + " km");
        System.out.println("Jarak dalam meter: " + jarakMeter + " m");
    }
}