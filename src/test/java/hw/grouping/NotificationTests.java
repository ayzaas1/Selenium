package hw.grouping;

import org.testng.annotations.Test;

public class NotificationTests extends Hooks{


    @Test(groups = {"notification"})
    public void sendEmailNotification() {
        System.out.println("Email Notification");

    }



    @Test(groups = {"notification","smoke"})
    public void sendSMSNotification() {
        System.out.println("SMS Notification");
    }

}
