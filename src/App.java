import java.util.ArrayList;
import java.util.Scanner;

public class App {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Category> categoryList = new ArrayList<>();
        
        Category roti = new Category("Roti");
        Category brownies = new Category("Brownies");
        Category kue = new Category("Kue Kering");
        
        categoryList.add(roti);
        categoryList.add(brownies);
        categoryList.add(kue);

        ArrayList<cProduk> produkList = new ArrayList<>();

        produkList.add(new Roti("Roti Coklat",15000,roti));
        produkList.add(new brownies("Brownies Keju",25000,brownies));
        produkList.add(new kue("Nastar",30000,kue));

        menu(produkList, categoryList);

    }

    static void menu(ArrayList<cProduk> produkList, ArrayList<Category> categoryList){

        int pilih = 0;

        do{

            System.out.println("\n|| TOKO ROTI ||");
            System.out.println("1. Kelola Kategori");
            System.out.println("2. Kelola Produk");
            System.out.println("3. Transaksi");
            System.out.println("4. Keluar");

            System.out.print("Pilih menu: ");
            try{
                pilih = input.nextInt();
                input.nextLine();
            } catch(Exception e){
                System.out.println("Input tidak valid! Masukkan angka 1-4.");
                input.nextLine();
                continue;
            }

            switch(pilih){

                case 1:
                    menuCategory(categoryList);
                    break;

                case 2:
                    menuProduk(produkList, categoryList);
                    break;

                case 3:
                    transaksi(produkList);
                    break;

            }

        }while(pilih != 4);

    }

    static void menuCategory(ArrayList<Category> categoryList){

        int pilih = 0;

        do{

            System.out.println("\n|| KELOLA KATEGORI ||");
            System.out.println("1. Lihat Kategori");
            System.out.println("2. Tambah Kategori");
            System.out.println("3. Edit Kategori");
            System.out.println("4. Hapus Kategori");
            System.out.println("5. Kembali");

            System.out.print("Pilih menu: ");
            try{
                pilih = input.nextInt();
                input.nextLine();
            } catch(Exception e){
                System.out.println("Input tidak valid!");
                input.nextLine();
                continue;
            }

            switch(pilih){

                case 1:
                    lihatCategory(categoryList);
                    break;

                case 2:
                    tambahCategory(categoryList);
                    break;

                case 3:
                    editCategory(categoryList);
                    break;

                case 4:
                    hapusCategory(categoryList);
                    break;

            }

        }while(pilih != 5);

    }

    static void menuProduk(ArrayList<cProduk> produkList, ArrayList<Category> categoryList){

        int pilih = 0;

        do{

            System.out.println("\n|| KELOLA PRODUK ||");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Edit Produk");
            System.out.println("4. Hapus Produk");
            System.out.println("5. Kembali");

            System.out.print("Pilih menu: ");
            try{
                pilih = input.nextInt();
                input.nextLine();
            } catch(Exception e){
                System.out.println("Input tidak valid!");
                input.nextLine();
                continue;
            }

            switch(pilih){

                case 1:
                    lihatProduk(produkList);
                    break;

                case 2:
                    tambahProduk(produkList, categoryList);
                    break;

                case 3:
                    editProduk(produkList, categoryList);
                    break;

                case 4:
                    hapusProduk(produkList);
                    break;

            }

        }while(pilih != 5);

    }

    static void lihatCategory(ArrayList<Category> categoryList){

        System.out.println("\n|| DAFTAR KATEGORI ||");

        if(categoryList.isEmpty()){
            System.out.println("Belum ada kategori.");
            return;
        }

        for(int i=0;i<categoryList.size();i++){

            Category c = categoryList.get(i);

            System.out.println((i+1) + ". " + c.getName());

        }

    }

    static void tambahCategory(ArrayList<Category> categoryList){

        System.out.print("Nama kategori: ");
        String nama = input.nextLine();

        Category categoryBaru = new Category(nama);

        categoryList.add(categoryBaru);

        System.out.println("Kategori berhasil ditambahkan!");

    }

    static void editCategory(ArrayList<Category> categoryList){

        if(categoryList.isEmpty()){
            System.out.println("Tidak ada kategori untuk diedit!");
            return;
        }

        lihatCategory(categoryList);

        System.out.print("Pilih nomor kategori yang akan diedit: ");
        try{
            int nomor = input.nextInt();
            input.nextLine();

            if(nomor < 1 || nomor > categoryList.size()){
                System.out.println("Nomor tidak valid!");
                return;
            }

            Category category = categoryList.get(nomor-1);

            System.out.print("Nama kategori baru: ");
            String nama = input.nextLine();

            category.setName(nama);

            System.out.println("Kategori berhasil diupdate!");

        } catch(Exception e){
            System.out.println("Input tidak valid!");
            input.nextLine();
        }

    }

    static void hapusCategory(ArrayList<Category> categoryList){

        if(categoryList.isEmpty()){
            System.out.println("Tidak ada kategori untuk dihapus!");
            return;
        }

        lihatCategory(categoryList);

        System.out.print("Pilih nomor kategori yang akan dihapus: ");
        try{
            int nomor = input.nextInt();
            input.nextLine();

            if(nomor < 1 || nomor > categoryList.size()){
                System.out.println("Nomor tidak valid!");
                return;
            }

            Category category = categoryList.get(nomor-1);
            System.out.print("Yakin ingin menghapus '" + category.getName() + "'? (y/n): ");
            String konfirmasi = input.nextLine();

            if(konfirmasi.equalsIgnoreCase("y")){
                categoryList.remove(nomor-1);
                System.out.println("Kategori berhasil dihapus!");
            } else {
                System.out.println("Pembatalan penghapusan kategori.");
            }

        } catch(Exception e){
            System.out.println("Input tidak valid!");
            input.nextLine();
        }

    }

    

    static void lihatProduk(ArrayList<cProduk> produkList){

        System.out.println("\n|| DAFTAR PRODUK ||");

        if(produkList.isEmpty()){
            System.out.println("Belum ada produk.");
            return;
        }

        for(int i=0;i<produkList.size();i++){

            cProduk p = produkList.get(i);

            System.out.println((i+1) + ". "
                    + p.getName()
                    + " (" + p.getCategory().getName() + ")"
                    + " - " + p.getPrice());

        }

    }

    static void tambahProduk(ArrayList<cProduk> produkList, ArrayList<Category> categoryList){

        System.out.print("Nama produk: ");
        String nama = input.nextLine();

        System.out.print("Harga: ");
        double harga = input.nextDouble();
        input.nextLine();

        lihatCategory(categoryList);

        System.out.print("Pilih nomor kategori: ");
        try{
            int nomorKat = input.nextInt();
            input.nextLine();

            if(nomorKat < 1 || nomorKat > categoryList.size()){
                System.out.println("Nomor kategori tidak valid!");
                return;
            }

            Category cat = categoryList.get(nomorKat-1);

            cProduk produkBaru;

            if(cat.getName().equalsIgnoreCase("Roti")){
                produkBaru = new Roti(nama, harga, cat);
            }
            else if(cat.getName().equalsIgnoreCase("Brownies")){
                produkBaru = new brownies(nama, harga, cat);
            }
            else if(cat.getName().equalsIgnoreCase("Kue Kering")){
                produkBaru = new kue(nama, harga, cat);
            }
            else{
                produkBaru = new cProduk(nama, harga, cat); // fallback
            }


            produkList.add(produkBaru);

            System.out.println("Produk berhasil ditambahkan!");

        } catch(Exception e){
            System.out.println("Input tidak valid!");
            input.nextLine();
        }

    }

    static void editProduk(ArrayList<cProduk> produkList, ArrayList<Category> categoryList){

        if(produkList.isEmpty()){
            System.out.println("Tidak ada produk untuk diedit!");
            return;
        }

        lihatProduk(produkList);

        System.out.print("Pilih nomor produk yang akan diedit: ");
        try{
            int nomor = input.nextInt();
            input.nextLine();

            if(nomor < 1 || nomor > produkList.size()){
                System.out.println("Nomor tidak valid!");
                return;
            }

            cProduk produk = produkList.get(nomor-1);

            System.out.println("\nEdit Produk: " + produk.getName());
            System.out.print("Nama produk baru (Enter untuk skip): ");
            String nama = input.nextLine();
            if(!nama.isEmpty()){
                produk.setName(nama);
            }

            System.out.print("Harga baru (Enter untuk skip): ");
            String hargaStr = input.nextLine();
            if(!hargaStr.isEmpty()){
                try{
                    double harga = Double.parseDouble(hargaStr);
                    produk.setPrice(harga);
                } catch(NumberFormatException e){
                    System.out.println("Format harga tidak valid!");
                }
            }

            System.out.println("Produk berhasil diupdate!");

        } catch(Exception e){
            System.out.println("Input tidak valid!");
            input.nextLine();
        }

    }

    static void hapusProduk(ArrayList<cProduk> produkList){

        if(produkList.isEmpty()){
            System.out.println("Tidak ada produk untuk dihapus!");
            return;
        }

        lihatProduk(produkList);

        System.out.print("Pilih nomor produk yang akan dihapus: ");
        try{
            int nomor = input.nextInt();
            input.nextLine();

            if(nomor < 1 || nomor > produkList.size()){
                System.out.println("Nomor tidak valid!");
                return;
            }

            cProduk produk = produkList.get(nomor-1);
            System.out.print("Yakin ingin menghapus '" + produk.getName() + "'? (y/n): ");
            String konfirmasi = input.nextLine();

            if(konfirmasi.equalsIgnoreCase("y")){
                produkList.remove(nomor-1);
                System.out.println("Produk berhasil dihapus!");
            } else {
                System.out.println("Pembatalan penghapusan produk.");
            }

        } catch(Exception e){
            System.out.println("Input tidak valid!");
            input.nextLine();
        }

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

        System.out.println("\n|| STRUK PEMBELIAN ||");

        order.showOrder();

    }

}