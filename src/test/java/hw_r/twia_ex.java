package hw_r;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class twia_ex {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.twia.org/");

        WebElement acceptButton = driver.findElement(By.xpath("//button[.='Accept']"));
        acceptButton.click();

        WebElement propertyOwnersBtn = driver.findElement(By.cssSelector("#mega-menu-item-40157"));
        propertyOwnersBtn.click();

        Actions actions = new Actions(driver);
        actions.moveToElement(propertyOwnersBtn).perform();

        WebElement reportClaim = driver.findElement(By.linkText("Report Claim"));
        reportClaim.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[.='Login Now']"))));

        WebElement loginButton = driver.findElement(By.xpath("//a[.='Login Now']"));


        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
//        loginButton.click();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        } catch (ElementClickInterceptedException e) {
            System.out.println("Login button intercepted");
            js.executeScript("arguments[0].click();", loginButton);
        }


        WebElement registerButton = driver.findElement(By.xpath("//a[.='Register Now' and @class=\"btn--icon btn--primary\"]"));
        js.executeScript("arguments[0].scrollIntoView(true);", registerButton);
        //actions.moveToElement(registerButton).perform();
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();

//        driver.quit();


    }
}
