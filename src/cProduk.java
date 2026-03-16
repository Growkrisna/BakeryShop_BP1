public class cProduk {

    private String name;
    private double price;
    private Category category;

    public cProduk(String name, double price, Category category){
        this.name = name;
        this.price = price;
        this.category = category;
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

}