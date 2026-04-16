import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class App3 {

    static Scanner input = new Scanner(System.in);
    protected cOrder cOrder;
    protected cCustomer customer;

    // Menyimpan semua transaksi hari ini
    static ArrayList<cOrder> laporanHariIni = new ArrayList<>();

    public static void main(String[] args) {

        int login = 0;
        while (login == 0) {
            System.out.print("Masukkan username: ");
            String username = input.nextLine();
            System.out.print("Masukkan password: ");
            String password = input.nextLine();

            if (username.equals("admin") && password.equals("admin")) {
                login = 1;
            } else {
                System.out.println("Username atau password salah!");
            }
        }

        ArrayList<Category> categoryList = new ArrayList<>();

        Category roti     = new Category("Roti");
        Category brownies = new Category("Brownies");
        Category kue      = new Category("Kue Kering");

        categoryList.add(roti);
        categoryList.add(brownies);
        categoryList.add(kue);

        ArrayList<cProduk> produkList = new ArrayList<>();

        produkList.add(new Roti(1,"Roti Coklat", 15000, roti));
        produkList.add(new brownies(2, "Brownies Keju", 25000, brownies));
        produkList.add(new kue(3, "Nastar", 30000, kue));

        ArrayList<cCustomer> customerList = new ArrayList<>();
        customerList.add(new cCustomer(1, "Riki", "08123"));

        menu(produkList, categoryList, customerList);
    }

    // =========================================================
    // MENU UTAMA
    // =========================================================

    static void menu(ArrayList<cProduk> produkList, ArrayList<Category> categoryList, ArrayList<cCustomer> customerList) {

        int pilih = 0;
        int menu  = 0;

        while (menu == 0) {

            System.out.println("\n|| DIAH COOKIES SHOP ||");
            System.out.println("1. Kelola Kategori");
            System.out.println("2. Kelola Produk");
            System.out.println("3. Kelola Customer");
            System.out.println("4. Transaksi");
            System.out.println("5. Keluar");

            System.out.print("Pilih menu: ");
            try {
                pilih = input.nextInt();
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input tidak valid! Masukkan angka 1-5.");
                input.nextLine();
                continue;
            }

            switch (pilih) {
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
                    // Hanya jalankan menu transaksi
                    transaksi(produkList, customerList);
                    break;
                case 5:
                    // Tampilkan laporan harian saat keluar
                    laporanPenjualan();
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    menu = 1;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // =========================================================
    // LAPORAN PENJUALAN HARI INI
    // =========================================================

    static void laporanPenjualan() {

        String tanggal = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║       LAPORAN PENJUALAN HARI INI         ║");
        System.out.println("║       Tanggal : " + tanggal + "               ║");
        System.out.println("╚══════════════════════════════════════════╝");

        if (laporanHariIni.isEmpty()) {
            System.out.println("  Belum ada transaksi hari ini.");
            System.out.println("══════════════════════════════════════════");
            return;
        }

        double totalPendapatan = 0;
        int    totalTransaksi  = 0;
        int    totalItem       = 0;

        for (int i = 0; i < laporanHariIni.size(); i++) {
            cOrder order = laporanHariIni.get(i);

            System.out.println("\n  [Transaksi #" + (i + 1) + "]");
            System.out.println("  Customer : " + order.getCustomer().getName());
            System.out.println("  ------------------------------------------");
            System.out.printf("  %-22s %4s %12s%n", "Produk", "Qty", "Subtotal");
            System.out.println("  ------------------------------------------");

            for (cDetailOrder detail : order.getDetails()) {
                int subtotal = (int)(detail.getProduk().getPrice() * detail.getJumlah());
                totalItem += detail.getJumlah();
                System.out.printf("  %-22s %4d  Rp%,8d%n",
                        detail.getProduk().getName(),
                        detail.getJumlah(),
                        subtotal);
            }

            System.out.println("  ------------------------------------------");

            double diskon = order.getDiskon();
            if (diskon > 0) {
                System.out.printf("  Diskon Member        : %.0f%%%n", diskon * 100);
            }

            double total = order.getTotal();
            System.out.printf("  Total                : Rp%,d%n", (int) total);

            totalPendapatan += total;
            totalTransaksi++;
        }

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║               R I N G K A S A N          ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf( "║  Jumlah Transaksi   : %-20d║%n", totalTransaksi);
        System.out.printf( "║  Total Item Terjual : %-20d║%n", totalItem);
        System.out.printf( "║  Total Pendapatan   : Rp%-18s║%n",
                String.format("%,d", (int) totalPendapatan));
        System.out.println("╚══════════════════════════════════════════╝");

        tampilkanLaporanPelanggan();
    }

    static void tampilkanLaporanPelanggan() {
        ArrayList<String> customerLabels = new ArrayList<>();
        ArrayList<Double> customerTotals = new ArrayList<>();

        for (cOrder order : laporanHariIni) {
            cCustomer customer = order.getCustomer();
            String customerLabel = customer.getId_Customer() == 0
                    ? "Tamu: " + customer.getName()
                    : "ID " + customer.getId_Customer() + " - " + customer.getName();

            double amount = order.getTotal();
            int index = -1;
            for (int i = 0; i < customerLabels.size(); i++) {
                if (customerLabels.get(i).equals(customerLabel)) {
                    index = i;
                    break;
                }
            }

            if (index >= 0) {
                customerTotals.set(index, customerTotals.get(index) + amount);
            } else {
                customerLabels.add(customerLabel);
                customerTotals.add(amount);
            }
        }

        if (customerLabels.isEmpty()) {
            return;
        }

        for (int i = 0; i < customerLabels.size() - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < customerLabels.size(); j++) {
                if (customerTotals.get(j) > customerTotals.get(maxIndex)) {
                    maxIndex = j;
                }
            }
            if (maxIndex != i) {
                String tempLabel = customerLabels.get(i);
                customerLabels.set(i, customerLabels.get(maxIndex));
                customerLabels.set(maxIndex, tempLabel);

                Double tempTotal = customerTotals.get(i);
                customerTotals.set(i, customerTotals.get(maxIndex));
                customerTotals.set(maxIndex, tempTotal);
            }
        }

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   LAPORAN PELANGGAN TERBESAR BERDASARKAN ║");
        System.out.println("║            JUMLAH PEMBELIAN               ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf("║ %-2s %-26s %10s ║%n", "No", "Pelanggan", "Total");
        System.out.println("╠══════════════════════════════════════════╣");

        for (int i = 0; i < customerLabels.size(); i++) {
            System.out.printf("║ %2d. %-26s Rp%,10d ║%n", i + 1,
                    customerLabels.get(i), (int) Math.round(customerTotals.get(i)));
        }

        System.out.println("╚══════════════════════════════════════════╝");
    }

    // =========================================================
    // TRANSAKSI
    // =========================================================

    static void transaksi(ArrayList<cProduk> produkList, ArrayList<cCustomer> customerList) {

        System.out.print("\nMasukkan ID Customer (0 jika tamu): ");
        int idInput;
        try {
            idInput = input.nextInt();
            input.nextLine();
        } catch (Exception e) {
            System.out.println("Input tidak valid, dilanjutkan sebagai tamu.");
            input.nextLine();
            idInput = 0;
        }

        cCustomer customer = null;

        if (idInput != 0) {
            for (cCustomer c : customerList) {
                if (c.getId_Customer() == idInput) {
                    customer = c;
                    break;
                }
            }
        }

        if (customer == null) {
            System.out.print("Nama Tamu: ");
            customer = new cCustomer(0, input.nextLine(), "-");
            System.out.println("Melanjutkan sebagai tamu (tidak ada diskon).");
        } else {
            System.out.println("Selamat datang, " + customer.getName() + "! (Diskon 10% untuk member)");
        }

        cOrder order = new cOrder(customer);

        if (customer.getId_Customer() != 0) {
            order.setDiskon(0.1);
        }

        int pilih;

        do {
            lihatProduk(produkList);
            System.out.println("0. Selesai");
            System.out.print("Pilih produk: ");

            try {
                pilih = input.nextInt();
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input tidak valid!");
                input.nextLine();
                pilih = -1;
                continue;
            }

            if (pilih > 0 && pilih <= produkList.size()) {
                System.out.print("Jumlah: ");
                try {
                    int jumlah = input.nextInt();
                    input.nextLine();
                    order.addDetail(new cDetailOrder(produkList.get(pilih - 1), jumlah));
                    System.out.println("Produk ditambahkan ke keranjang.");
                } catch (Exception e) {
                    System.out.println("Input jumlah tidak valid!");
                    input.nextLine();
                }
            } else if (pilih != 0) {
                System.out.println("Nomor produk tidak valid!");
            }

        } while (pilih != 0);

        if (!order.getDetails().isEmpty()) {
            System.out.println("\n|| STRUK PEMBELIAN ||");
            order.showOrder();
            laporanHariIni.add(order);
            System.out.println("Transaksi berhasil disimpan ke laporan harian.");
        } else {
            System.out.println("Tidak ada produk dipilih, transaksi dibatalkan.");
        }
    }

    // =========================================================
    // MENU KATEGORI
    // =========================================================

    static void menuCategory(ArrayList<Category> categoryList) {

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

    static void lihatCategory(ArrayList<Category> categoryList) {

        System.out.println("\n|| DAFTAR KATEGORI ||");

        if (categoryList.isEmpty()) {
            System.out.println("Belum ada kategori.");
            return;
        }

        for (int i = 0; i < categoryList.size(); i++) {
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

    // =========================================================
    // MENU PRODUK
    // =========================================================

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

            // Disesuaikan dengan nama class yang ada: brownies dan kue (huruf kecil)
            if (cat.getName().equalsIgnoreCase("Roti")) {
                produkBaru = new Roti(nomorKat, nama, harga, cat);
            } else if (cat.getName().equalsIgnoreCase("Brownies")) {
                produkBaru = new brownies(nomorKat, nama, harga, cat);
            } else if (cat.getName().equalsIgnoreCase("Kue Kering")) {
                produkBaru = new kue(nomorKat, nama, harga, cat);
            } else {
                produkBaru = new cProduk(nomorKat, nama, harga, cat);
            }

            produkList.add(produkBaru);
            System.out.println("Produk berhasil ditambahkan!");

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

    // =========================================================
    // MENU CUSTOMER
    // =========================================================

    static void menuCustomer(ArrayList<cCustomer> customerList) {

        int pilih = 0;

        do {
            System.out.println("\n|| KELOLA CUSTOMER ||");
            System.out.println("1. Lihat Customer");
            System.out.println("2. Tambah Customer");
            System.out.println("3. Edit Customer");
            System.out.println("4. Hapus Customer");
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

                case 1:
                    lihatCustomer(customerList);
                    break;

                case 2:
                    System.out.print("ID Customer: ");
                    int id = input.nextInt();
                    input.nextLine();
                    System.out.print("Nama: ");
                    String nama = input.nextLine();
                    System.out.print("No. Telepon: ");
                    String phone = input.nextLine();
                    customerList.add(new cCustomer(id, nama, phone));
                    System.out.println("Customer berhasil ditambahkan!");
                    break;

                case 3:
                    lihatCustomer(customerList);
                    System.out.print("Pilih nomor urut: ");
                    try {
                        int idx = input.nextInt() - 1;
                        input.nextLine();
                        if (idx >= 0 && idx < customerList.size()) {
                            System.out.print("Nama Baru: ");
                            customerList.get(idx).setName(input.nextLine());
                            System.out.print("No. Telepon Baru: ");
                            customerList.get(idx).setPhone(input.nextLine());
                            System.out.println("Customer berhasil diupdate!");
                        } else {
                            System.out.println("Nomor urut tidak valid!");
                        }
                    } catch (Exception e) {
                        System.out.println("Input tidak valid!");
                        input.nextLine();
                    }
                    break;

                case 4:
                    lihatCustomer(customerList);
                    System.out.print("Pilih nomor urut: ");
                    try {
                        int hps = input.nextInt() - 1;
                        input.nextLine();
                        if (hps >= 0 && hps < customerList.size()) {
                            System.out.print("Yakin ingin menghapus '" + customerList.get(hps).getName() + "'? (y/n): ");
                            String konfirmasi = input.nextLine();
                            if (konfirmasi.equalsIgnoreCase("y")) {
                                customerList.remove(hps);
                                System.out.println("Customer berhasil dihapus!");
                            } else {
                                System.out.println("Pembatalan penghapusan customer.");
                            }
                        } else {
                            System.out.println("Nomor urut tidak valid!");
                        }
                    } catch (Exception e) {
                        System.out.println("Input tidak valid!");
                        input.nextLine();
                    }
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 5);
    }

    static void lihatCustomer(ArrayList<cCustomer> customerList) {

        System.out.println("\n|| DAFTAR CUSTOMER ||");

        if (customerList.isEmpty()) {
            System.out.println("Belum ada customer.");
            return;
        }

        for (int i = 0; i < customerList.size(); i++) {
            cCustomer c = customerList.get(i);
            System.out.println((i + 1) + ". [ID: " + c.getId_Customer() + "] "
                    + c.getName() + " - " + c.getPhone());
        }
    }
}