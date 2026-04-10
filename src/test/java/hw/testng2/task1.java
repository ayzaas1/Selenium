package hw.testng2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.Driver;

import java.util.ArrayList;
import java.util.List;

import static utils.Driver.driver;

/*
TASK #1
1. go to https://www.eatthismuch.com/
2. click on "Browse Foods"
3. create 6 Lists of:
- Title
- Calories
- Carbs
- Fat
- Protein
- Sugar
4. verify the sizes of lists are equal
 */

public class task1 {


    @BeforeMethod
    public void setup() {
        Driver.getDriver("chrome");
        driver.get("https://www.eatthismuch.com/");
    }


    @Test
    public void test1() {

        WebElement browseFoods = driver.findElement(By.linkText("Browse Foods"));
        browseFoods.click();

        List<WebElement> titles = driver.findElements(By.xpath("//a[@class='svelte-k5vk40']"));
        List<WebElement> calories = driver.findElements(By.xpath("//td[@data-label='Cal']"));
        List<WebElement> carbs = driver.findElements(By.xpath("//td[@data-label='Carbs']"));
        List<WebElement> allFat = driver.findElements(By.xpath("//td[@data-label='Fat']"));
        List<WebElement> allProtein = driver.findElements(By.xpath("//td[@data-label='Protein']"));

        List<List<WebElement>> allLists = new ArrayList<>(List.of(titles, calories, carbs, allFat, allProtein));
        List<String> listNames = List.of("Titles", "Calories", "Carbs", "Fat", "Protein");


        for (int i = 0; i < allLists.size(); i++) {
            List<WebElement> list = allLists.get(i);
            String name = listNames.get(i);
            Assert.assertTrue(list.size()==20);
            System.out.println(name + " size is " + list.size());

        }

    }


}














