import java.util.ArrayList;
import java.util.Scanner;


class Buku {
    private String isbn;
    private String judul;

    public Buku(String isbn, String judul) {
        this.isbn = isbn;
        this.judul = judul;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getJudul() {
        return judul;
    }
}


class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<Buku> daftarBuku;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarBuku = new ArrayList<>();
    }

    public void pinjam(Buku buku) {
        daftarBuku.add(buku);
    }

    public void tampilkanData() {
        System.out.println("======================================================");
        System.out.println("NIM     : " + nim);
        System.out.println("Nama    : " + nama);
        System.out.println("----------------------------------------------------------------------------------------");
        System.out.printf("| %-3s | %-35s | %-40s |\n", "No", "Isbn", "Judul");
        System.out.println("----------------------------------------------------------------------------------------");
        int no = 1;
        for (Buku buku : daftarBuku) {
            System.out.printf("| %-3d | %-35s | %-40s |\n", no, buku.getIsbn(), buku.getJudul());
            no++;
        }
        System.out.println("----------------------------------------------------------------------------------------");
    }
}

public class PeminjamanBuku {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input data mahasiswa
        System.out.print("Masukkan NIM mahasiswa: ");
        String nim = sc.nextLine();
        System.out.print("Masukkan Nama mahasiswa: ");
        String nama = sc.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        while (true) {
            System.out.print("Masukkan ISBN buku (ketik 'selesai' untuk berhenti): ");
            String isbn = sc.nextLine();
            if (isbn.equalsIgnoreCase("selesai")) {
                break;
            }
            System.out.print("Masukkan Judul buku: ");
            String judul = sc.nextLine();

            Buku buku = new Buku(isbn, judul);
            mhs.pinjam(buku);
        }

        mhs.tampilkanData();
        sc.close();
    }
}
