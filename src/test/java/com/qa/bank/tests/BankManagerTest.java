//package com.qa.bank.tests;
//
//import com.qa.bank.pages.BankLoginPage;
//import com.qa.bank.pages.BankManagerPage;
//import org.testng.annotations.Parameters;
//import org.testng.annotations.Test;
//import utils.ConfigReader;
//
////TASK 1:
//    /*
//1-Click BankManagerLoginButton(create a method under LoginPage to click)
//2-Create a new ManagerPage and find all the elements
//3-Click AddCustomer Button and fill the blanks
//4-Validate the pop-up contains "Customer added successfully"
//5-Click Ok button
//6-Create BankManagerTest Class and call the method
//  -->One from LoginPage (click)
//  -->One from ManagerPage (all the actions)
//NOTE:You can call the name of method -->ValidateAddCustomerFunctionality
// */
//
//
//public class BankManagerTest extends BankTestBase {
//
//    @Test
//    public void validateAddCustomerFunctionality() throws InterruptedException {
//        BankLoginPage bankLoginPage = new BankLoginPage(driver);
//        bankLoginPage.clickBankManagerLoginButton();
//
//        BankManagerPage bankManagerPage = new BankManagerPage(driver);
//        bankManagerPage.addCustomerFunctionality(driver, "Aizada", "A", "60600",
//                "Customer added successfully");
//
//    }
//    //TASK 2
///*
//1-Continue from previous Test
//2-Click Open Account Button
//3-Choose your name from the List
//4-Choose Dollar from the List
//5-Click process button and validate the text contains "Account created successfully"
//6-Click customers Button and search your name
//
//
//NOTE: To store List<WebElement>
//   @FindBy(xpath...)
//   List<WebElement> elements;
//NOTE 2: You do not need to create another test or page class
// */
//
//
//    @Test
//    public void openCustomerFunctionality() throws InterruptedException {
//        BankLoginPage bankLoginPage = new BankLoginPage(driver);
//        bankLoginPage.clickBankManagerLoginButton();
//
//        BankManagerPage bankManagerPage = new BankManagerPage(driver);
//        bankManagerPage.addCustomerFunctionality(driver, ConfigReader.readProperty("bank_name"), ConfigReader.readProperty("bank_lastName"), ConfigReader.readProperty("bank_zipCode"), ConfigReader.readProperty("bank_addedCustomerMessage"));
//        bankManagerPage.checkOpenCustomerFunctionality(driver, ConfigReader.readProperty("bank_customerName"), "Dollar", "Account created successfully");
//
//    }
//
//    @Parameters({"firstName", "lastName","zipCode", "customerFullName", "addedCustomerMessages", "createdAccountMessage","currency" })
//    @Test
//    public void validateGetCustomerFunctionality(String firstName, String lastName, String zipCode,
//                                                 String customerFullName, String addedCustomerMessages,
//                                                 String createdAccountMessage, String currency) throws InterruptedException {
//
//        BankLoginPage bankLoginPage = new BankLoginPage(driver);
//        bankLoginPage.clickBankManagerLoginButton();
//
//        BankManagerPage bankManagerPage = new BankManagerPage(driver);
//        bankManagerPage.addCustomerFunctionality(driver, firstName, lastName, zipCode, addedCustomerMessages);
//        bankManagerPage.checkOpenCustomerFunctionality(driver, customerFullName, currency, createdAccountMessage);
//        bankManagerPage.getCustomerInformationFunctionality(firstName, lastName, zipCode);
//        bankManagerPage.clickHomeButton();
//        bankLoginPage.clickCustomerLoginButton();
//
//    }
//
//}
