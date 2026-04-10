package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.time.Duration;

public class ActionMethods {

    @Test
    public void ContextClick() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/context_menu");

        Actions actions = new Actions(driver);

        WebElement box = driver.findElement(By.cssSelector("#hot-spot"));
        actions.contextClick(box).perform();
    }


    @Test
    public void practiceContextClick() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");

        Actions actions = new Actions(driver);

        //right click
        WebElement box = driver.findElement(By.xpath("//span[.='right click me']"));
        actions.contextClick(box).perform();

    }


    @Test
    public void doubleClick() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");

        Actions actions = new Actions(driver);

        //double click
        WebElement doubleClick = driver.findElement(By.xpath("//button[.='Double-Click Me To See Alert']"));
        actions.doubleClick(doubleClick).perform();

    }

}

