package hw.grouping;

import org.testng.annotations.Test;

public class UserTests extends Hooks{



    @Test(groups = {"smoke","user"})
    public void registerUser(){
        System.out.println("Register User");
    }

    @Test(groups = {"regression","user"})
    public void deleteUser(){
        System.out.println("Delete User");
    }

    @Test(groups = {"regression"})
    public void updateUserProfile(){
        System.out.println("Update User Profile");
    }


}
