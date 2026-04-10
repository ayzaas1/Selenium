package selectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SelectBasics {


    @Test
    public void selectMethods() throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://the-internet.herokuapp.com/dropdown");


        WebElement optionBox = driver.findElement(By.xpath("//select[@id='dropdown']"));
        Select select = new Select(optionBox);//works on the box provided

        //to Validate "DEFAULT" option (the default text)

        String actualDefault = select.getFirstSelectedOption().getText();
        String expectedDefault = "Please select an option";


        select.selectByVisibleText("Option 1");//it chooses the option with the text provided
        Thread.sleep(2000);

        select.selectByValue("2");// it chooses option 2 with attribute "value= "2""
        Thread.sleep(2000);

        select.selectByIndex(1);


        List<WebElement> allOptions = select.getOptions();

        List<String> expectedOptions = Arrays.asList("Please select an option", "Option 1", "Option 2");


        for (int i = 0; i < allOptions.size(); i++) {
            Assert.assertEquals(allOptions.get(i).getText(), expectedOptions.get(i));
        }

        for (WebElement option : allOptions) {
            System.out.println(option.getText());

        }


    }
}
