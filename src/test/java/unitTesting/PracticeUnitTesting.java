package unitTesting;

import org.testng.Assert;
import org.testng.annotations.Test;

public class PracticeUnitTesting {
    /*
 apple=>*pple
 null => null
 AAAA => null
 "" =>"";
  */

    public static void main(String[] args) {
        System.out.println(replaceA("apple"));
        System.out.println(replaceA("banana"));
        System.out.println(replaceA("Ayana"));
        System.out.println(replaceA("apple"));
        System.out.println(replaceA(null));
        System.out.println(replaceA("  "));
    }


    public static String replaceA(String str) {
        if (str == null) return null;
        if (str.trim().isEmpty()) System.out.println("Please do not enter empty value");
        return str.replace("a", "*").replace("A", "*");
    }

    @Test
    public void test1() {
        Assert.assertEquals(replaceA("apple"), "*pple");
    }
}
