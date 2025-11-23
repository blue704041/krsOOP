public class modul6_Main {
    public static void main(String[] args) {
        modul6_Perpustakaan perpus = new modul6_Perpustakaan("Kampus X");
        
        modul6_Penulis p1 = new modul6_Penulis("Budi Santoso");
        modul6_Penulis p2 = new modul6_Penulis("Sari Dewi");
        modul6_Penulis p3 = new modul6_Penulis("Ahmad Rizki");
        modul6_Penulis p4 = new modul6_Penulis("Maya Sari");
        
        // Buku Teknologi (5 buku)
        modul6_Buku t1 = new modul6_Buku("Java Programming", "teknologi", 2023);
        t1.tambahPenulis(p1);
        
        modul6_Buku t2 = new modul6_Buku("Web Development", "teknologi", 2022);
        t2.tambahPenulis(p2);
        
        modul6_Buku t3 = new modul6_Buku("Machine Learning", "teknologi", 2024);
        t3.tambahPenulis(p3);
        t3.tambahPenulis(p1);
        
        modul6_Buku t4 = new modul6_Buku("Database System", "teknologi", 2023);
        t4.tambahPenulis(p4);
        
        modul6_Buku t5 = new modul6_Buku("Mobile Apps", "teknologi", 2022);
        t5.tambahPenulis(p1);
        
        // Buku Filsafat (5 buku)
        modul6_Buku f1 = new modul6_Buku("Filsafat Barat", "filsafat", 2021);
        f1.tambahPenulis(p2);
        
        modul6_Buku f2 = new modul6_Buku("Etika Modern", "filsafat", 2020);
        f2.tambahPenulis(p3);
        
        modul6_Buku f3 = new modul6_Buku("Pemikiran Plato", "filsafat", 2023);
        f3.tambahPenulis(p4);
        
        modul6_Buku f4 = new modul6_Buku("Logika Dasar", "filsafat", 2022);
        f4.tambahPenulis(p1);
        
        modul6_Buku f5 = new modul6_Buku("Filsafat Timur", "filsafat", 2024);
        f5.tambahPenulis(p2);
        
        // Buku Sejarah (5 buku)
        modul6_Buku s1 = new modul6_Buku("Sejarah Indonesia", "sejarah", 2021);
        s1.tambahPenulis(p3);
        
        modul6_Buku s2 = new modul6_Buku("Perang Dunia 2", "sejarah", 2020);
        s2.tambahPenulis(p4);
        
        modul6_Buku s3 = new modul6_Buku("Sejarah Eropa", "sejarah", 2023);
        s3.tambahPenulis(p1);
        
        modul6_Buku s4 = new modul6_Buku("Revolusi Industri", "sejarah", 2022);
        s4.tambahPenulis(p2);
        
        modul6_Buku s5 = new modul6_Buku("Sejarah Asia", "sejarah", 2024);
        s5.tambahPenulis(p3);
        
        // Buku Agama (5 buku)
        modul6_Buku a1 = new modul6_Buku("Studi Al-Quran", "agama", 2021);
        a1.tambahPenulis(p4);
        
        modul6_Buku a2 = new modul6_Buku("Sejarah Islam", "agama", 2020);
        a2.tambahPenulis(p1);
        
        modul6_Buku a3 = new modul6_Buku("Fiqh Modern", "agama", 2023);
        a3.tambahPenulis(p2);
        
        modul6_Buku a4 = new modul6_Buku("Tasawuf", "agama", 2022);
        a4.tambahPenulis(p3);
        
        modul6_Buku a5 = new modul6_Buku("Perbandingan Agama", "agama", 2024);
        a5.tambahPenulis(p4);
        
        // Buku Psikologi (5 buku)
        modul6_Buku ps1 = new modul6_Buku("Psikologi Umum", "psikologi", 2021);
        ps1.tambahPenulis(p1);
        
        modul6_Buku ps2 = new modul6_Buku("Kepribadian", "psikologi", 2020);
        ps2.tambahPenulis(p2);
        
        modul6_Buku ps3 = new modul6_Buku("Psikologi Sosial", "psikologi", 2023);
        ps3.tambahPenulis(p3);
        
        modul6_Buku ps4 = new modul6_Buku("Terapi Mental", "psikologi", 2022);
        ps4.tambahPenulis(p4);
        
        modul6_Buku ps5 = new modul6_Buku("Psikologi Anak", "psikologi", 2024);
        ps5.tambahPenulis(p1);
        
        // Buku Politik (5 buku)
        modul6_Buku po1 = new modul6_Buku("Sistem Politik", "politik", 2021);
        po1.tambahPenulis(p2);
        
        modul6_Buku po2 = new modul6_Buku("Demokrasi", "politik", 2020);
        po2.tambahPenulis(p3);
        
        modul6_Buku po3 = new modul6_Buku("Kebijakan Publik", "politik", 2023);
        po3.tambahPenulis(p4);
        
        modul6_Buku po4 = new modul6_Buku("Hubungan Internasional", "politik", 2022);
        po4.tambahPenulis(p1);
        
        modul6_Buku po5 = new modul6_Buku("Teori Politik", "politik", 2024);
        po5.tambahPenulis(p2);
        
        // Buku Fiksi (5 buku)
        modul6_Buku fi1 = new modul6_Buku("Negeri 5 Menara", "fiksi", 2021);
        fi1.tambahPenulis(p3);
        
        modul6_Buku fi2 = new modul6_Buku("Laskar Pelangi", "fiksi", 2020);
        fi2.tambahPenulis(p4);
        
        modul6_Buku fi3 = new modul6_Buku("Bumi Manusia", "fiksi", 2023);
        fi3.tambahPenulis(p1);
        
        modul6_Buku fi4 = new modul6_Buku("Ayat-ayat Cinta", "fiksi", 2022);
        fi4.tambahPenulis(p2);
        
        modul6_Buku fi5 = new modul6_Buku("Sang Pemimpi", "fiksi", 2024);
        fi5.tambahPenulis(p3);
        
        modul6_Buku[] semuaBuku = {t1,t2,t3,t4,t5, f1,f2,f3,f4,f5, s1,s2,s3,s4,s5, 
                           a1,a2,a3,a4,a5, ps1,ps2,ps3,ps4,ps5, po1,po2,po3,po4,po5, 
                           fi1,fi2,fi3,fi4,fi5};
        
        for (modul6_Buku buku : semuaBuku) {
            perpus.tambahBuku(buku);
        }
        
        perpus.tampilkanSemua();
        
        perpus.tampilkanByKategori("teknologi");
    }
}