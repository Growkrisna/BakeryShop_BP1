import java.util.ArrayList;

public class cOrder {

    private cCustomer customer;
    private ArrayList<cDetailOrder> detailList = new ArrayList<>();
    private double diskon = 0;

    public cOrder(cCustomer customer){
        this.customer = customer;
    }

    public cCustomer getCustomer(){
        return customer;
    }

    public void addDetail(cDetailOrder detail){

        detailList.add(detail);

    }

    public void setDiskon(double diskon){
        this.diskon = diskon;
    }

    public double getDiskon(){
    return diskon;
}

    public ArrayList<cDetailOrder> getDetails(){
        return detailList;
    }

    public double getTotal(){

        double total = 0;

        for(cDetailOrder d : detailList){

            total += d.getSubtotal();

        }

        total = total - (total * diskon);
        return total;

    }

    public void showOrder(){

        System.out.println("Customer : " + customer.getName());
        System.out.println("|| Detail Pesanan ||");

        for(cDetailOrder d : detailList){

            d.showDetail();

        }

        System.out.println("Total : " + getTotal());

    }

}