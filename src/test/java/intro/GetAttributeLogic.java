package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class GetAttributeLogic {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://katalon-demo-cura.herokuapp.com/profile.php#login");

        WebElement userName = driver.findElement(By.xpath("//input[@aria-describedby='demo_username_label']"));
        System.out.println(userName.getText());
        System.out.println(userName.getDomAttribute("value"));
        System.out.println(userName.getDomAttribute("placeholder"));
    }
}
