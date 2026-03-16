import java.util.ArrayList;
import java.util.Scanner;

public class App {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        Category roti = new Category("Roti");
        Category brownies = new Category("Brownies");
        Category kue = new Category("Kue Kering");

        ArrayList<cProduk> produkList = new ArrayList<>();

        produkList.add(new cProduk("Roti Coklat",15000,roti));
        produkList.add(new cProduk("Brownies Keju",25000,brownies));
        produkList.add(new cProduk("Nastar",30000,kue));

        menu(produkList);

    }

    static void menu(ArrayList<cProduk> produkList){

        int pilih;

        do{

            System.out.println("\n=== TOKO ROTI ===");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Transaksi");
            System.out.println("4. Keluar");

            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            switch(pilih){

                case 1:
                    lihatProduk(produkList);
                    break;

                case 2:
                    tambahProduk(produkList);
                    break;

                case 3:
                    transaksi(produkList);
                    break;

            }

        }while(pilih != 4);

    }

    static void lihatProduk(ArrayList<cProduk> produkList){

        System.out.println("\n=== DAFTAR PRODUK ===");

        for(int i=0;i<produkList.size();i++){

            cProduk p = produkList.get(i);

            System.out.println((i+1) + ". "
                    + p.getName()
                    + " (" + p.getCategory().getName() + ")"
                    + " - " + p.getPrice());

        }

    }

    static void tambahProduk(ArrayList<cProduk> produkList){

        System.out.print("Nama produk: ");
        String nama = input.nextLine();

        System.out.print("Harga: ");
        double harga = input.nextDouble();
        input.nextLine();

        System.out.print("Kategori: ");
        String kategori = input.nextLine();

        Category cat = new Category(kategori);

        cProduk produkBaru = new cProduk(nama,harga,cat);

        produkList.add(produkBaru);

        System.out.println("Produk berhasil ditambahkan!");

    }

    static void transaksi(ArrayList<cProduk> produkList){

        System.out.print("Nama Customer: ");
        String nama = input.nextLine();

        cCustomer customer = new cCustomer(0, nama, "");

        cOrder order = new cOrder(customer);

        int pilih;

        do{

            lihatProduk(produkList);

            System.out.println("0. Selesai");

            System.out.print("Pilih produk: ");
            pilih = input.nextInt();

            if(pilih != 0){

                System.out.print("Jumlah: ");
                int jumlah = input.nextInt();
                input.nextLine();

                cDetailOrder detail =
                        new cDetailOrder(produkList.get(pilih-1), jumlah);

                order.addDetail(detail);

            }

        }while(pilih != 0);

        System.out.println("\n=== STRUK PEMBELIAN ===");

        order.showOrder();

    }

}