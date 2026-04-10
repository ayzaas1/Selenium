package hw.grouping;

import org.testng.annotations.Test;

public class OrderTests extends Hooks{

    @Test(groups = {"smoke","order"})
    public void createOrder(){
        System.out.println("Create Order");
    }

    @Test(groups = {"regression","order"})
    public void cancelOrder(){
        System.out.println("Cancel Order");
    }

    @Test(groups = {"order"})
    public void trackOrder(){
        System.out.println("Track Order");
    }


}
