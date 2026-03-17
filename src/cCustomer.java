public class cCustomer {

    private int id_Customer;
    private String name;
    private String phone;

    public cCustomer(int id_Customer, String nama, String phone){
        this.id_Customer = id_Customer;
        this.name = nama;
        this.phone = phone;
    }

    void setName(String name){
        this.name = name;
    }

    void setPhone(String phone){
        this.phone = phone;
    }

    public int getId_Customer(){
        return id_Customer;
    }

    public String getName(){
        return name;
    }

    public String getPhone(){
        return phone;
    }

}