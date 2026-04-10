//package jsMethods;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//import utils.BrowserUtils;
//
//import java.time.Duration;
//
//public class JavaScriptMethods {
//
//    @Test
//    public void practice() {
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://codewise.academy/");
//
//
//        WebElement watchVideo = driver.findElement(By.linkText("Watch Presentation"));
//
//        //1==> webElement
////        watchVideo.click(); // Lets say it didn't work
//
//
//        //2==>Actions class
////        Actions actions = new Actions(driver);
////        actions.click(watchVideo).perform();
//
//
//        //3==>JavaScript
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].click()", watchVideo);
//
//    }
//
//    @Test
//    public void practiceJS() throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://demoqa.com/radio-button");
//
//
//        WebElement yes = driver.findElement(By.xpath("//label[@for='yesRadio']"));
////        yes.click();
//
//
////        Actions actions = new Actions(driver);
////        actions.click(yes).perform();
//
////        JavascriptExecutor js = (JavascriptExecutor) driver;
////        js.executeScript("arguments[0].click()", yes);
//
//        BrowserUtils.clickJS(driver, yes);//called from utils
//        WebElement paragraph = driver.findElement(By.xpath("//p[@class='mt-3']"));
//        Assert.assertEquals(paragraph.getText(), "You have selected Yes");
//
//
//    }
//
//
//    @Test
//    public void scrollIntoViewPractice() throws InterruptedException {
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://codewise.academy/");
//
//
//        WebElement instructor = driver.findElement(By.xpath("//div[.='Ahmet']"));
//
////        JavascriptExecutor js = (JavascriptExecutor) driver;
////        js.executeScript("arguments[0].scrollIntoView(true)", instructor);
//
//
//        BrowserUtils.scrollWithJS(driver, instructor);
//
//        Thread.sleep(2000);
//
//        WebElement itCareer = driver.findElement(By.xpath("//div[contains(text(),'Start your ')]"));
////        js.executeScript("arguments[0].scrollIntoView(true)", itCareer);
//
//        BrowserUtils.scrollWithJS(driver, itCareer);
//
//
//    }
//
//
//    @Test
//    public void practiceScroll() throws InterruptedException {
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
//
//
//        WebElement button3 = driver.findElement(By.cssSelector("#newWindowsBtn"));
//        BrowserUtils.scrollWithJS(driver,button3);
//        button3.click();
//
//    }
//}
