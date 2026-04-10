package hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import utils.BrowserUtils;
import utils.Driver;

import java.util.List;

import static utils.Driver.driver;

/*
1. Go to http://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html
2. From "Dropdown Menu(s)" select: Python, Maven, Javascript
3. From "Checkboxe(s)" select all 4 checkboxes
4. From "Radio Button(s)" select Blue
5. From "Selected & Disabled" select Pumpkin
6. From "Checkboxe(s)" deselect checkbox option 1 & 2
7. From "Radio Button(s)" select Green
8. From "Dropdown Menu(s)" select: Java
 */
public class CheckboxesAndRadiobuttons {


    @Test
    public void task4(){

        Driver.getDriver("chrome");
        driver.get("http://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");

        WebElement dropDown1 = driver.findElement(By.id("dropdowm-menu-1"));
        BrowserUtils.selectBy(dropDown1,"python","value");

        WebElement dropDown2 = driver.findElement(By.id("dropdowm-menu-2"));
        BrowserUtils.selectBy(dropDown2,"Maven","text");

        WebElement dropDown3 = driver.findElement(By.id("dropdowm-menu-3"));
        BrowserUtils.selectBy(dropDown3,"javascript","value");


        List<WebElement>boxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
        for (WebElement box : boxes) {
            if (!box.isSelected() && box.isDisplayed() && box.isEnabled()){
                box.click();
            }
        }


        WebElement blueButton = driver.findElement(By.cssSelector("input[value='blue']"));
        blueButton.click();
        WebElement pumpkinButton = driver.findElement(By.cssSelector("input[value='pumpkin']"));
        pumpkinButton.click();

        for (int i = 0; i < boxes.size(); i++) {
            if (i==0 || i==1){
                if (boxes.get(i).isSelected() && boxes.get(i).isDisplayed() && boxes.get(i).isEnabled() ){
                    boxes.get(i).click();
                }
            }
        }

        driver.findElement(By.cssSelector("input[value='green']")).click();
        BrowserUtils.selectBy(dropDown1,"java","value");

    }
}
