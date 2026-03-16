import java.util.ArrayList;

public class cOrder {

    private cCustomer customer;
    private ArrayList<cDetailOrder> detailList = new ArrayList<>();

    public cOrder(cCustomer customer){
        this.customer = customer;
    }

    public void addDetail(cDetailOrder detail){

        detailList.add(detail);

    }

    public double getTotal(){

        double total = 0;

        for(cDetailOrder d : detailList){

            total += d.getSubtotal();

        }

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