

    //TASK 3:
/*
1-create a test case like validateBankTransaction
2-Copy everything from testCase2 from ManagerTest to here
3-Click Home Button
4-Click Customer Login
5-Find your name from list and click login
6-Validate Welcome yourName !!
8-Click Deposit Button
9-Provide amount 500 and validate "Deposit Successful" and color is red
10-Click withdrawal button
11-Provide amount 300 and validate "Transaction successful and color is red
12-Store the balance 200 in int variable.
13-Click Transaction
14-Get the amount 500 and subtract from 300 from list and validate actual and
expected are matching (int variable value should equal the subtraction amount)
15-driver.quit
 */
//    @Test
//    public void validateBankTransaction() throws InterruptedException {
//        BankLoginPage bankLoginPage = new BankLoginPage(driver);
//        bankLoginPage.clickBankManagerLoginButton();
//
//        BankManagerPage bankManagerPage = new BankManagerPage(driver);
//        bankManagerPage.addCustomerFunctionality(driver, "Aizada", "A", "60645", "Customer added successfully");
//        bankManagerPage.checkOpenCustomerFunctionality(driver, "Aizada A", "Dollar", "Account created successfully");
//        bankManagerPage.clickHomeButton();
//        bankLoginPage.clickCustomerLoginButton();
//
//        BankCustomerPage bankCustomerPage = new BankCustomerPage(driver);
//        bankCustomerPage.selectCustomerName("Aizada A");
//        bankCustomerPage.validateWelcomeMessage("Aizada A");
//        bankCustomerPage.validateDeposit(500);
//        Thread.sleep(1000);
//        bankCustomerPage.validateWithdrawal(300);
//        Thread.sleep(1000);
////        bankCustomerPage.validateBalance();
////        Thread.sleep(3000);
////        driver.quit();
////    }
//
//
//    @Test
//    public void validateTransactionFunctionality() throws InterruptedException {
//
//        BankLoginPage bankLoginPage = new BankLoginPage(driver);
//        bankLoginPage.clickBankManagerLoginButton();
//
//        BankManagerPage bankManagerPage = new BankManagerPage(driver);
//        bankManagerPage.addCustomerFunctionality(driver, "Aizada", "A", "60645", "Customer added successfully");
//        bankManagerPage.checkOpenCustomerFunctionality(driver, "Aizada A", "Dollar", "Account created successfully");
//        bankManagerPage.getCustomerInformationFunctionality("Aizada", "A", "60645");
//        bankManagerPage.clickHomeButton();
//        bankLoginPage.clickCustomerLoginButton();
//        BankCustomerPageAhmet bankCustomerPageAhmet = new BankCustomerPageAhmet(driver);
//        bankCustomerPageAhmet.transactionFunctionality("Aizada A", "Welcome Aizada A !!", "500", "Deposit Successful",
//                "300", "Transaction successful", "rgba(255, 0, 0, 1)");
//
//
//    }
//}
