package intro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IntroToSelenium {
    public static void main(String[] args) {


        //create an object from WebDriver or ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();//to maximize screen
        //It will go to the website
        driver.get("https://www.amazon.com/");
        //actual comes from website
        String actualTitle = driver.getTitle(); //to make sure we are on the correct page
        System.out.println(actualTitle);
        String expectedTitle = "Amazon.com. Spend less. Smile more."; //it comes from you,(story)

        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Amazon title is passed");
        } else {
            System.out.println("Amazon title is failed");
        }

        driver.get("https://www.facebook.com/");//go to the facebook.com and validate the title

        String facebookActualTitle = driver.getTitle();
        String facebookExpectedTitle = "Facebook - log in or sign up";

        if (facebookActualTitle.equals(facebookExpectedTitle)) {
            System.out.println("Facebook Title is Passed");
        } else {
            System.out.println("Facebook Title is Failed");
        }

        String actualFacebookURL = driver.getCurrentUrl(); //to make sure you are on the correct page
        String expectedFacebookURL = "https://www.facebook.com/";

        System.out.println(actualFacebookURL.equals(expectedFacebookURL) ? "URL PASSED" : "URL FAILED");

        driver.close();//it closes the browser
    }
}

