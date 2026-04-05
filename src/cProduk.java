public class cProduk {

    protected String name;
    protected double price;
    protected Category category;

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

class Roti extends cProduk {

    public Roti(String name, double price, Category category){
        super(name, price, category);
    }

}

class brownies extends cProduk {

    public brownies(String name, double price, Category category){
        super(name, price, category);
    }

}

class kue extends cProduk {

    public kue(String name, double price, Category category){
        super(name, price, category);
    }

}