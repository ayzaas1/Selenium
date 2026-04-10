package hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import utils.Driver;

import java.util.List;

import static utils.Driver.driver;

public class WebTablesHW2 {


    @Test
    public void webTables2() {
        Driver.getDriver("chrome");
        driver.get("https://the-internet.herokuapp.com/tables");
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']//tbody/tr"));
        for (WebElement row : rows) {
            List<WebElement>columns = row.findElements(By.tagName("td"));
            if (columns.size()>=4){
                String firstName = columns.get(1).getText();
                String lastName = columns.get(0).getText();
                String webSite = columns.get(4).getText();
                System.out.println(firstName + " " + lastName + " - " + webSite);

            }
        }


    }
}
