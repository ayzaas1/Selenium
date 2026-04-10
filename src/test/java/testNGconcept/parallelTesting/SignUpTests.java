package testNGconcept.parallelTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SignUpTests {


    WebDriver driver;

    @Parameters("browser")
    @BeforeClass
    public void setup(String browser) {
        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equals("edge")) {
            driver = new EdgeDriver();
        }
    }


    @Test
    public void signUpWithEmail() throws InterruptedException {
        driver.get("https://www.google.com/");
        Thread.sleep(2000);
    }


    @Test
    public void signUpWithMobile() throws InterruptedException {
        driver.get("https://www.google.com/");
        Thread.sleep(2000);
    }

    @Test
    public void invelodSignUp() throws InterruptedException {
        driver.get("https://www.google.com/");
        Thread.sleep(2000);
    }
}



