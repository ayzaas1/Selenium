package hw.grouping;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class Hooks {

    @BeforeSuite(groups = {"order","regression","smoke","notification"})
    public void beforeSuite() {
        System.out.println("This is Before Suite!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }


    @BeforeMethod(groups = {"order","regression","smoke","notification"})
    public void beforeMethod() {
        System.out.println("This is Before Method!!!");
    }

}

