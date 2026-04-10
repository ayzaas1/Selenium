package alerts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class BrowserPopUpPractice {


    @Test
    public void regularBrowser() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/geolocation");

        WebElement location = driver.findElement(By.xpath("//button"));
        location.click();
    }


    @Test
    public void browserWithDisabledLocation() {


        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.geolocation", 2);//if 1 - allow, 0- ask, 2 - block
        options.setExperimentalOption("prefs", prefs);


        WebDriver driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/geolocation");

        WebElement location = driver.findElement(By.xpath("//button"));
        location.click();

    }

}
