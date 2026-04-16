public class cProduk {

    protected int id;
    protected String name;
    protected double price;
    protected Category category;

    public cProduk(int id, String name, double price, Category category){
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public int getId_produk(){
        return id;
    }

    void setName(String name){
        this.name = name;
    }

    void setPrice(double price){
        this.price = price;
    }


    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    public Category getCategory(){
        return category;
    }

        public String getInfoTambahan() {
        return "";
    }

}

class Roti extends cProduk {
    private int kadaluarsa; 
    
    public Roti(int id_produk, String name, double price, Category category) {
        super(id_produk, name, price, category);
        this.kadaluarsa = 3;
    }
    
    public void setKadaluarsa(int hari) {
        this.kadaluarsa = hari;
    }
    
    public int getKadaluarsa() {
        return kadaluarsa;
    }
    
    @Override
    public String getInfoTambahan() {
        return "Kadaluarsa: " + kadaluarsa + " hari";
    }

}

class brownies extends cProduk {
    private String topping;
    
    public brownies(int id_produk, String name, double price, Category category) {
        super(id_produk, name, price, category);
        this.topping = "Keju";
    }
    

    public void setTopping(String topping) {
        this.topping = topping;
    }
    
    public String getTopping() {
        return topping;
    }
    
    @Override
    public String getInfoTambahan() {
        return "Topping: " + topping;
    }

}

class kue extends cProduk {

    private String bentuk;
    
    public kue(int id_produk, String name, double price, Category category) {
        super(id_produk, name, price, category);
        this.bentuk = "Bulat";
    }
    
    public void setBentuk(String bentuk) {
        this.bentuk = bentuk;
    }
    
    public String getBentuk() {
        return bentuk;
    }
    
    @Override
    public String getInfoTambahan() {
        return "Bentuk: " + bentuk;
    }


}