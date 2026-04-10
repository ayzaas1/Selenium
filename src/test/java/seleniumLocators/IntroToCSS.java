package seleniumLocators;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class IntroToCSS {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");


        WebElement username = driver.findElement(By.cssSelector("input[id='user-name']"));
        username.sendKeys("standard_user");


        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        password.sendKeys("secret_sauce");
        Thread.sleep(1000);

        WebElement login = driver.findElement(By.cssSelector("input[id ='login-button']"));
        login.click();
        String correctURL = driver.getCurrentUrl();
        if (correctURL.contains("inventory.html")) {
            System.out.println("URL is passed");
        } else {
            System.out.println("URL is failed");
        }


        /*TASK:
1. add "Sauce Labs Backpack" to cart
2. add "Sauce Labs Bolt T-shirt" to cart
3. go to cart
4. click on "Checkout"
5. enter first name, last name, zipcode
6. click on "Continue"
7. click on "Finish"
8. verify "Thank you for your order!" text isDisplayed
*/


        WebElement backpack = driver.findElement(By.cssSelector("button[id='add-to-cart-sauce-labs-backpack']"));
        backpack.click();

        WebElement tshirt = driver.findElement(By.cssSelector("button[id='add-to-cart-sauce-labs-bolt-t-shirt']"));
        tshirt.click();

        WebElement bag = driver.findElement(By.cssSelector("a[class='shopping_cart_link']"));
        bag.click();

        WebElement checkOut = driver.findElement(By.cssSelector("button[id='checkout']"));
        checkOut.click();


        Faker faker = new Faker();
//        faker.name().firstName();
//        faker.name().lastName();

        WebElement firstName = driver.findElement(By.cssSelector("input[id='first-name']"));
        firstName.sendKeys(faker.name().firstName());


        WebElement secondName = driver.findElement(By.cssSelector("input[id='last-name']"));
        secondName.sendKeys(faker.name().lastName());

        WebElement zipcode = driver.findElement(By.cssSelector("input[id='postal-code']"));
        zipcode.sendKeys(faker.address().zipCode());

        Thread.sleep(1000);

        driver.findElement(By.cssSelector("input[type='submit']")).click();
        driver.findElement(By.cssSelector("button[id='finish']")).click();


        WebElement header = driver.findElement(By.cssSelector("h2[class='complete-header']"));
        if (header.isDisplayed()) {
            System.out.println("Header passed!");
        } else {
            System.out.println("Header failed((");
        }
        Thread.sleep(3000);
        driver.quit();
    }



}
