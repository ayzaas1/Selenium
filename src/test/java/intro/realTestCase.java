package intro;

//  Test Case - Open Godaddy.com and validate it's Page title and the url.
//    Steps to Automate:
//            1. Launch browser of your choice say., Firefox, chrome etc.
//            2. Open this URL - https://www.godaddy.com/ and Maximize
//3. Get Title of page and validate it.(if conditions) expected title -->take it from website practice
//3. Get URL of current page and validate it.          expected url from website
//            4. Close browser.


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class realTestCase {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.godaddy.com/");
        String godaddyActualTitle = driver.getTitle();
        System.out.println(godaddyActualTitle);
        String godaddyExpectedTitle = "Domain Names, Websites, Hosting & Online Marketing Tools - GoDaddy";
        if (godaddyActualTitle.equals(godaddyExpectedTitle)) {
            System.out.println("Godaddy title is passed");
        } else {
            System.out.println("Godaddy title is failed");
        }
        String godaddyActualURL = driver.getCurrentUrl();
        String godaddyExpectedURL = "https://www.godaddy.com/";
        System.out.println(godaddyActualURL.equals(godaddyExpectedURL) ? "GoDaddy URL passed" : "GoDaddy URL failed");

        Thread.sleep (2000);

        driver.get("https://www.thespruceeats.com/");

        String actualTitle = driver.getTitle();
        String expectedTitle = "The Spruce Eats - Make Your Best Meal";
        System.out.println(actualTitle.equals(expectedTitle) ? "Title is passed" : "Title is filed");

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.thespruceeats.com/";
        System.out.println(actualURL.equals(expectedURL) ? "URL PASSED" : "URL FAILED");
        driver.quit();


    }
}
