package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class PracticeActions {
    /*
    TASK 1:
 1-Navigate to the website "https://skpatro.github.io/demo/iframes/"
 2-Click Pavilion
 3-Hover Over Selenium then click Selenium-Phyton
 4-Print out all the links(only links) and validate size is 22
 TASK2:
 1-Click the category 1 button
 2-Validate the header is "Category Archives: SeleniumTesting"
 3-Print out the top of the each box(text) and validate size is 9 I showed you during manual steps
     */


    @Test
    public void test1() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://skpatro.github.io/demo/iframes/");

        String firstWindow = driver.getWindowHandle();
        System.out.println(firstWindow);

        WebElement pavilion = driver.findElement(By.xpath("//a[contains(text(),'Pavilion')]"));
        pavilion.click();

        Actions actions = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(firstWindow)) {
                driver.switchTo().window(window);
            }
        }

        WebElement selenium = driver.findElement(By.xpath("//ul[@id='primary-menu']//span[.='Selenium' and @class='menu-text']"));
        actions.moveToElement(selenium).perform();


        WebElement python = driver.findElement(By.xpath("//ul[@id='primary-menu']//li//span[@class='menu-item-text']//span[.='Selenium-Python']"));
        python.click();


        List<WebElement> allLinks = driver.findElements(By.xpath("//p/a"));
        for (WebElement allLink : allLinks) {
            System.out.println(allLink.getText());
        }
        Assert.assertEquals(allLinks.size(), 22);
    }


    @Test
    public void test2() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://skpatro.github.io/demo/iframes/");


        String firstPage = driver.getWindowHandle();

        driver.switchTo().frame(0);
        WebElement category1 = driver.findElement(By.linkText("Category1"));
        category1.click();


        Set<String> windowHandles = driver.getWindowHandles();
        for (String windowHandle : windowHandles) {
            if (!windowHandle.equals(firstPage)) {
                driver.switchTo().window(windowHandle);
            }
        }


        String title = driver.getTitle();
        System.out.println(title);


        WebElement header = driver.findElement(By.xpath("//h1[contains(text(),'Category Archives: ')]"));
        Assert.assertEquals(header.getText(), "Category Archives: SeleniumTesting");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        List<WebElement> boxes = driver.findElements(By.xpath("//div[@class='post-entry-content']/h3"));
        for (WebElement box : boxes) {
            wait.until(ExpectedConditions.visibilityOf(box));
            System.out.println("Title: " + box.getText());
        }
        Assert.assertEquals(boxes.size(), 9);

    }


    /*TASK3:
 1-Go to the iframe tab
 2-print out "I am inside Frame"
 3-Click category 3
 4-print out the header "Category Archives: SoftwareTesting"
     */
    @Test
    public void test3() {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://skpatro.github.io/demo/iframes/");


        driver.switchTo().frame(0);

        WebElement text = driver.findElement(By.cssSelector("#frametext"));
        System.out.println(text.getText());


        driver.switchTo().parentFrame();

        String firstPage = driver.getWindowHandle();

        driver.switchTo().frame(1);

        WebElement category3 = driver.findElement(By.linkText("Category3"));
        category3.click();


        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(firstPage)) {
                driver.switchTo().window(window);
            }
        }

        WebElement header = driver.findElement(By.xpath("//h1[contains(text(),'Category Archives: ')]"));
        System.out.println(header.getText());
    }



}
