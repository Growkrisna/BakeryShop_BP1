import java.util.ArrayList;
import java.util.Scanner;
import java.sql.*;
import java.time.LocalDate;

public class App {

    static Scanner input = new Scanner(System.in);
    private static int cusId = 1;
    static ArrayList<cOrder> laporanHariIni = new ArrayList<>();

    public static void main(String[] args) {

        ArrayList<Category> categoryList = new ArrayList<>();

        Category roti = new Category("Roti");
        Category brownies = new Category("Brownies");
        Category kue = new Category("Kue Kering");

        categoryList.add(roti);
        categoryList.add(brownies);
        categoryList.add(kue);

        ArrayList<cProduk> produkList = new ArrayList<>();
        produkList.add(new Roti(1,"Roti Coklat",15000,roti));
        produkList.add(new brownies(2,"Brownies Keju",25000,brownies));
        produkList.add(new kue(3,"Nastar",30000,kue));

        ArrayList<cCustomer> customerList = new ArrayList<>();
        customerList.add(new cCustomer(cusId++, "Riki", "08123"));

        int login = 0;

        while (login == 0) {
            System.out.print("Username: ");
            String username = input.nextLine();
            System.out.print("Password: ");
            String password = input.nextLine();

            if (username.equals("admin") && password.equals("admin")) {
                login = 1;

                int pilih = 0;

                while(login == 1){

                    System.out.println("\n|| TOKO ROTI ||");
                    System.out.println("1. Kelola Kategori");
                    System.out.println("2. Kelola Produk");
                    System.out.println("3. Kelola Customer");
                    System.out.println("4. Transaksi");
                    System.out.println("5. Keluar");

                    System.out.print("Pilih menu: ");
                    pilih = input.nextInt();
                    input.nextLine();

                    switch(pilih){

                        case 1:
                            menuCategory(categoryList);
                            break;

                        case 2:
                            menuProduk(produkList, categoryList);
                            break;

                        case 3:
                            menuCustomer(customerList);
                            break;

                        case 4:
                            transaksi(produkList, customerList);
                            break;

                        case 5:
                            laporanPenjualan();
                            login = 0;
                            break;
                    }
                }
            }
        }
    }

    static void transaksi(ArrayList<cProduk> produkList, ArrayList<cCustomer> customerList){

    System.out.println("1. Pilih Customer");
    System.out.println("2. Tamu");
    System.out.print("Pilih: ");
    int pilihCust = input.nextInt();
    input.nextLine();

cCustomer customer = null;

if(pilihCust == 1){

    System.out.println("\nDaftar Customer:");
    for(int i = 0; i < customerList.size(); i++){
        System.out.println((i + 1) + ". " + customerList.get(i).getName());
    }

    System.out.print("Pilih ID Customer: ");
    int id = input.nextInt();
    input.nextLine();

    for(cCustomer c : customerList){
        if(c.getId_Customer() == id){
            customer = c;
            break;
        }
    }

    if(customer == null){
        System.out.println("Customer tidak ditemukan!");
        return;
    }

} else {

    System.out.print("Nama Tamu: ");
    customer = new cCustomer(0, input.nextLine(), "-");

}

        cOrder order = new cOrder(customer);

        if(customer.getId_Customer() != 0){
            order.setDiskon(0.1); 
        }

        int pilih;
        while(true){
            lihatProduk(produkList);
            System.out.println("0. Selesai");
            System.out.print("Pilih : ");
            pilih = input.nextInt();
            System.out.println("");

            if(pilih > 0){
                System.out.print("Jumlah: ");
                int jumlah = input.nextInt();
                input.nextLine();

                order.addDetail(new cDetailOrder(produkList.get(pilih-1), jumlah));
            } else if(pilih == 0){
                break;
            }
        }

        if(!order.getDetails().isEmpty()){
            order.showOrder();
            laporanHariIni.add(order);

            try {
        System.out.println("");
        System.out.println("DEBUG: mulai koneksi database...");

        Connection conn = Koneksi.getConnection();

        if(conn == null){
            System.out.println("Koneksi ke database GAGAL!");
            return;
        }

        System.out.println("Koneksi ke database BERHASIL!");
 
        int idOrder = simpanOrder(conn, order);

        if(idOrder == -1){
            System.out.println("Gagal menyimpan order!");
            return;
        }

        simpanDetail(conn, idOrder, order);

        System.out.println("Transaksi berhasil disimpan ke database!");

    } catch (Exception e){

        System.out.println("Terjadi error saat menyimpan transaksi!");
        e.printStackTrace();

    }
        }
    }
    static void laporanPenjualan() {
    System.out.println("\n=== LAPORAN HARI INI: " + LocalDate.now() + " ===");
    
    if(laporanHariIni.isEmpty()) {
        System.out.println("Belum ada transaksi hari ini!");
        return;
    }
    
    // Hitung total pendapatan
    double totalPendapatan = 0;
    for(cOrder o : laporanHariIni) {
        totalPendapatan += o.getTotal();
    }
    
    System.out.println("Total transaksi: " + laporanHariIni.size());
    System.out.println("Total pendapatan: Rp" + totalPendapatan);
    
    // Kumpulkan data belanja per customer (MEMBER aja)
    String[] namaCustomer = new String[100];
    double[] totalBelanja = new double[100];
    int jumlahCustomer = 0;
    double totalBelanjaTamu = 0;
    
    for(cOrder order : laporanHariIni) {
        String nama = order.getCustomer().getName();
        int idCustomer = order.getCustomer().getId_Customer();
        double total = order.getTotal();
        
        if(idCustomer == 0) {
            totalBelanjaTamu += total;
        } else {
            boolean found = false;
            for(int i = 0; i < jumlahCustomer; i++) {
                if(namaCustomer[i].equals(nama)) {
                    totalBelanja[i] += total;
                    found = true;
                    break;
                }
            }
            if(!found) {
                namaCustomer[jumlahCustomer] = nama;
                totalBelanja[jumlahCustomer] = total;
                jumlahCustomer++;
            }
        }
    }
    
    for(int i = 0; i < jumlahCustomer - 1; i++) {
        for(int j = 0; j < jumlahCustomer - i - 1; j++) {
            if(totalBelanja[j] < totalBelanja[j + 1]) {
                double tempTotal = totalBelanja[j];
                totalBelanja[j] = totalBelanja[j + 1];
                totalBelanja[j + 1] = tempTotal;
                
                String tempNama = namaCustomer[j];
                namaCustomer[j] = namaCustomer[j + 1];
                namaCustomer[j + 1] = tempNama;
            }
        }
    }

    System.out.println("\n=== CUSTOMER BELANJA ===");
    if(jumlahCustomer == 0) {
        System.out.println("Tidak ada customer member");
    } else {
        for(int i = 0; i < jumlahCustomer; i++) {
            System.out.println((i+1) + ". " + namaCustomer[i] + " - Rp" + totalBelanja[i]);
        }
    }
    
    System.out.println("\n=== TOTAL BELANJA TAMU ===");
    System.out.println("Rp" + totalBelanjaTamu);
    System.out.println("\n");
}

    static void menuCustomer(ArrayList<cCustomer> customerList){

        int pilih;

        while(true){
            System.out.println("\n1. Lihat");
            System.out.println("2. Tambah");
            System.out.println("3. Hapus");
            System.out.println("4. Kembali");
            System.out.println("Pilih menu: ");

            pilih = input.nextInt();
            input.nextLine();

            switch(pilih){

                case 1:
                    System.out.println("\nCustomer:");
                    for(int i = 0; i < customerList.size(); i++){
                        System.out.println((i + 1) + ". " + customerList.get(i).getName());
                    }
                    break;

                case 2:

                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Phone: ");
                    String phone = input.nextLine();

                    customerList.add(new cCustomer(cusId++, nama,phone));
                    break;

                case 3:
                    System.out.print("Index: ");
                    int i = input.nextInt()-1;
                    input.nextLine();

                    customerList.remove(i);
                    break;

                case 4:
                    return;
            }

        }
    }

    static void lihatCategory(ArrayList<Category> categoryList){
        System.out.println("\nKategori:");
        for(int i = 0; i < categoryList.size(); i++){
            System.out.println((i + 1) + ". " + categoryList.get(i).getName());
        }
    }

    static void tambahCategory(ArrayList<Category> categoryList) {

        System.out.print("Nama kategori: ");
        String nama = input.nextLine();
        categoryList.add(new Category(nama));
        System.out.println("Kategori berhasil ditambahkan!");
    }

    static void editCategory(ArrayList<Category> categoryList) {

        if (categoryList.isEmpty()) {
            System.out.println("Tidak ada kategori untuk diedit!");
            return;
        }

        lihatCategory(categoryList);

        System.out.print("Pilih nomor kategori yang akan diedit: ");
        try {
            int nomor = input.nextInt();
            input.nextLine();

            if (nomor < 1 || nomor > categoryList.size()) {
                System.out.println("Nomor tidak valid!");
                return;
            }

            System.out.print("Nama kategori baru: ");
            categoryList.get(nomor - 1).setName(input.nextLine());
            System.out.println("Kategori berhasil diupdate!");

        } catch (Exception e) {
            System.out.println("Input tidak valid!");
            input.nextLine();
        }
    }

    static void hapusCategory(ArrayList<Category> categoryList) {

        if (categoryList.isEmpty()) {
            System.out.println("Tidak ada kategori untuk dihapus!");
            return;
        }

        lihatCategory(categoryList);

        System.out.print("Pilih nomor kategori yang akan dihapus: ");
        try {
            int nomor = input.nextInt();
            input.nextLine();

            if (nomor < 1 || nomor > categoryList.size()) {
                System.out.println("Nomor tidak valid!");
                return;
            }

            System.out.print("Yakin ingin menghapus '" + categoryList.get(nomor - 1).getName() + "'? (y/n): ");
            String konfirmasi = input.nextLine();

            if (konfirmasi.equalsIgnoreCase("y")) {
                categoryList.remove(nomor - 1);
                System.out.println("Kategori berhasil dihapus!");
            } else {
                System.out.println("Pembatalan penghapusan kategori.");
            }

        } catch (Exception e) {
            System.out.println("Input tidak valid!");
            input.nextLine();
        }
    }

    static void menuCategory(ArrayList<Category>categoryList){

        int pilih = 0;

        do {
            System.out.println("\n|| KELOLA KATEGORI ||");
            System.out.println("1. Lihat Kategori");
            System.out.println("2. Tambah Kategori");
            System.out.println("3. Edit Kategori");
            System.out.println("4. Hapus Kategori");
            System.out.println("5. Kembali");

            System.out.print("Pilih menu: ");
            try {
                pilih = input.nextInt();
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input tidak valid!");
                input.nextLine();
                continue;
            }

            switch (pilih) {
                case 1: lihatCategory(categoryList);  break;
                case 2: tambahCategory(categoryList); break;
                case 3: editCategory(categoryList);   break;
                case 4: hapusCategory(categoryList);  break;
                case 5: break;
                default: System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 5);
    }

    static void lihatProduk(ArrayList<cProduk> produkList) {

        System.out.println("\n|| DAFTAR PRODUK ||");

        if (produkList.isEmpty()) {
            System.out.println("Belum ada produk.");
            return;
        }

        for (int i = 0; i < produkList.size(); i++) {
            cProduk p = produkList.get(i);
            System.out.println((i + 1) + ". "
                    + p.getName()
                    + " (" + p.getCategory().getName() + ")"
                    + " - Rp" + (int) p.getPrice());
        }
    }

    static void tambahProduk(ArrayList<cProduk> produkList, ArrayList<Category> categoryList) {

        System.out.print("Nama produk: ");
        String nama = input.nextLine();

        System.out.print("Harga: ");
        double harga;
        try {
            harga = input.nextDouble();
            input.nextLine();
        } catch (Exception e) {
            System.out.println("Format harga tidak valid!");
            input.nextLine();
            return;
        }

        lihatCategory(categoryList);

        System.out.print("Pilih nomor kategori: ");
        try {
            int nomorKat = input.nextInt();
            input.nextLine();

            if (nomorKat < 1 || nomorKat > categoryList.size()) {
                System.out.println("Nomor kategori tidak valid!");
                return;
            }

            Category cat = categoryList.get(nomorKat - 1);
            cProduk produkBaru;

            if(cat.getName().equalsIgnoreCase("Roti")) {
        Roti roti = new Roti(nomorKat, nama, harga, cat);
        
        // Tanya kadaluarsa
        System.out.print("Kadaluarsa (hari, default 3): ");
        String inputKadaluarsa = input.nextLine();
        if(!inputKadaluarsa.isEmpty()) {
            roti.setKadaluarsa(Integer.parseInt(inputKadaluarsa));
        }
        
        produkBaru = roti;
        System.out.println("Roti berhasil ditambahkan!");
        
    } else if(cat.getName().equalsIgnoreCase("Brownies")) {
        brownies brownies = new brownies(nomorKat, nama, harga, cat);
        
        System.out.print("Topping (Keju/Coklat/Vanilla, default Keju): ");
        String inputTopping = input.nextLine();
        if(!inputTopping.isEmpty()) {
            brownies.setTopping(inputTopping);
        }
        
        produkBaru = brownies;
        System.out.println("Brownies berhasil ditambahkan!");
        
    } else if(cat.getName().equalsIgnoreCase("Kue Kering")) {
        kue kue = new kue(nomorKat, nama, harga, cat);
        
        System.out.print("Bentuk (Bulat/Kotak/Donat/Bebas, default Bulat): ");
        String inputBentuk = input.nextLine();
        if(!inputBentuk.isEmpty()) {
            kue.setBentuk(inputBentuk);
        }
        
        produkBaru = kue;
        System.out.println("Kue berhasil ditambahkan!");
        
    } else {
        produkBaru = new cProduk(nomorKat, nama, harga, cat);
        System.out.println("Produk berhasil ditambahkan!");
    

            produkList.add(produkBaru);
            System.out.println("Produk berhasil ditambahkan!");

        }
    } catch (Exception e) {
            System.out.println("Input tidak valid!");
            input.nextLine();
        }
    }

    static void editProduk(ArrayList<cProduk> produkList, ArrayList<Category> categoryList) {

        if (produkList.isEmpty()) {
            System.out.println("Tidak ada produk untuk diedit!");
            return;
        }

        lihatProduk(produkList);

        System.out.print("Pilih nomor produk yang akan diedit: ");
        try {
            int nomor = input.nextInt();
            input.nextLine();

            if (nomor < 1 || nomor > produkList.size()) {
                System.out.println("Nomor tidak valid!");
                return;
            }

            cProduk produk = produkList.get(nomor - 1);

            System.out.println("\nEdit Produk: " + produk.getName());
            System.out.print("Nama produk baru (Enter untuk skip): ");
            String nama = input.nextLine();
            if (!nama.isEmpty()) {
                produk.setName(nama);
            }

            System.out.print("Harga baru (Enter untuk skip): ");
            String hargaStr = input.nextLine();
            if (!hargaStr.isEmpty()) {
                try {
                    produk.setPrice(Double.parseDouble(hargaStr));
                } catch (NumberFormatException e) {
                    System.out.println("Format harga tidak valid!");
                }
            }

            System.out.println("Produk berhasil diupdate!");

        } catch (Exception e) {
            System.out.println("Input tidak valid!");
            input.nextLine();
        }
    }

    static void hapusProduk(ArrayList<cProduk> produkList) {

        if (produkList.isEmpty()) {
            System.out.println("Tidak ada produk untuk dihapus!");
            return;
        }

        lihatProduk(produkList);

        System.out.print("Pilih nomor produk yang akan dihapus: ");
        try {
            int nomor = input.nextInt();
            input.nextLine();

            if (nomor < 1 || nomor > produkList.size()) {
                System.out.println("Nomor tidak valid!");
                return;
            }

            System.out.print("Yakin ingin menghapus '" + produkList.get(nomor - 1).getName() + "'? (y/n): ");
            String konfirmasi = input.nextLine();

            if (konfirmasi.equalsIgnoreCase("y")) {
                produkList.remove(nomor - 1);
                System.out.println("Produk berhasil dihapus!");
            } else {
                System.out.println("Pembatalan penghapusan produk.");
            }

        } catch (Exception e) {
            System.out.println("Input tidak valid!");
            input.nextLine();
        }
    }

static void menuProduk(ArrayList<cProduk> produkList, ArrayList<Category> categoryList) {

        int pilih = 0;

        do {
            System.out.println("\n|| KELOLA PRODUK ||");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Edit Produk");
            System.out.println("4. Hapus Produk");
            System.out.println("5. Kembali");

            System.out.print("Pilih menu: ");
            try {
                pilih = input.nextInt();
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input tidak valid!");
                input.nextLine();
                continue;
            }

            switch (pilih) {
                case 1: lihatProduk(produkList);                break;
                case 2: tambahProduk(produkList, categoryList); break;
                case 3: editProduk(produkList, categoryList);   break;
                case 4: hapusProduk(produkList);                break;
                case 5: break;
                default: System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 5);
    }

    public static int simpanOrder(Connection conn, cOrder order) throws Exception {
    String sql = "INSERT INTO orders (customer_id, customer_name, diskon, total) VALUES (?, ?, ?, ?)";

    PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

    ps.setInt(1, order.getCustomer().getId_Customer());
    ps.setString(2, order.getCustomer().getName());
    ps.setDouble(3, order.getDiskon());
    ps.setDouble(4, order.getTotal());

    ps.executeUpdate();

    ResultSet rs = ps.getGeneratedKeys();
    if(rs.next()){
        return rs.getInt(1);
    }

    return -1;
    }

    public static void simpanDetail(Connection conn, int idOrder, cOrder order) throws Exception {

    String sql = "INSERT INTO detail_order (id_order, id_produk, jumlah) VALUES (?, ?, ?)";

PreparedStatement ps = conn.prepareStatement(sql);

for(cDetailOrder d : order.getDetails()){

    ps.setInt(1, idOrder);
    ps.setInt(2, d.getProduk().getId_produk());
    ps.setInt(3, d.getJumlah());

    ps.executeUpdate();
}


}

}