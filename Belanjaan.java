import java.util.Scanner;

public class Belanjaan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //Barang pertama

        System.out.println("Masukkan Nama Barang1: ");
        String namaBarang = input.nextLine();
        System.out.println("Masukkan Harga Barang1: ");
        Double hargaBarang = input.nextDouble();
        
        //Barang kedua
        
        System.out.println("Masukkan Nama Barang2: ");
        String namaBarang2 = input.next();
        System.out.println("Masukkan Harga Barang2: ");
        Double hargaBarang2 = input.nextDouble();

        //Output
        
        System.out.println("========================= ");
        System.out.println("Nama Barang 1: " + namaBarang);
        System.out.println("Harga Barang 1: Rp" + hargaBarang);
        System.out.println("Nama Barang 2: " + namaBarang2);
        System.out.println("Harga Barang 2: Rp" + hargaBarang2);

    }
}