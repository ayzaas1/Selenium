package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class FindElements {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("file:///C:/Users/ayzaa/Desktop/codeWiseWebsite.html");


//loop

        List<WebElement> boxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
        for (WebElement box : boxes) {
            if (box.isDisplayed() && box.isEnabled() && !box.isSelected()) {
                box.click();
            }
        }


        driver.navigate().to("https://the-internet.herokuapp.com/");
        List<WebElement> links = driver.findElements(By.xpath("//li//a[@href]"));
        for (WebElement link : links) {
            System.out.println(link.getText());
        }
        System.out.println(links.size());


        driver.navigate().to("https://the-internet.herokuapp.com/");
        List<WebElement> allinks = driver.findElements(By.xpath("//li//a[@href]"));
        int counter = 0;
        for (WebElement link : allinks) {
            if (link.getText().length() >= 12) {
                System.out.println(link.getText());
                counter++;
            }
        }
        System.out.println(counter);

        Thread.sleep(3000);
        driver.quit();
    }
}

