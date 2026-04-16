public class cDetailOrder {

    private cProduk produk;
    private int jumlah;

    public cDetailOrder(cProduk produk, int jumlah){
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public cProduk getProduk(){
    return produk;
    }

    public int getJumlah(){
        return jumlah;
    }

    public double getSubtotal(){
        return produk.getPrice() * jumlah;
    }

    public void showDetail(){

        System.out.println(
                produk.getName() +
                " x " + jumlah +
                " = " + getSubtotal()
        );

    }

}