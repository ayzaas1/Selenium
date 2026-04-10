package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class HorizontalSlider {

    @Test
    public void practice() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/horizontal_slider");


        WebElement slider = driver.findElement(By.xpath("//input"));
        slider.click();


        WebElement range = driver.findElement(By.xpath("//span[@id='range']"));


        String expectedRange = "3.5";

        while (!range.getText().equals(expectedRange)) {
            slider.sendKeys(Keys.ARROW_RIGHT);//it presses right button on the keyboard
            Thread.sleep(1000);

        }


        Assert.assertEquals(range.getText(),expectedRange);//it makes the code real, without -  it is just a  waste


    }


}
