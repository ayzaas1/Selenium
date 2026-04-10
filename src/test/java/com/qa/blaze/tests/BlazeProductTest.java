package com.qa.blaze.tests;

import com.qa.blaze.pages.BlazeMainPage;
import com.qa.blaze.pages.BlazeProductPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class BlazeProductTest extends BlazeTestBase {


    @Test(dataProvider = "products",dataProviderClass = BlazeTestData.class)
    public void validateProductInformation(String category,String product,String price,
                                           String description,String message) throws InterruptedException {
        //I need to choose Category
        BlazeMainPage blazeMainPage=new BlazeMainPage();
        blazeMainPage.chooseCategory(category);
        //I need to choose Product and validate information
        BlazeProductPage blazeProductPage=new BlazeProductPage();
        blazeProductPage.chooseProduct(product);

        blazeProductPage.productInformation(product,price, description,message);
    }

}
