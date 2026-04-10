package unitTesting;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestUserName {


    public boolean isValidUsername(String username) {
        if (username == null) return false;
        if (username.length() < 5 || username.length() > 15) return false;
        if (!Character.isLetter(username.charAt(0))) return false;
        return username.matches("[a-zA-Z0-9_]+");
    }

    @Test
    public void test() {
        Assert.assertFalse(isValidUsername(null));
    }

    @Test
    public void test1() {
        Assert.assertTrue(isValidUsername("username"));
    }

    @Test
    public void test2() {
        Assert.assertFalse(isValidUsername(null));
    }


    @Test
    public void testMinLength() {
        Assert.assertFalse(isValidUsername("hi"));
    }


    @Test
    public void testMaxLength() {
        Assert.assertFalse(isValidUsername("lengthIsMoreThanFifteen"));
    }

    @Test
    public void test5() {
        Assert.assertFalse(isValidUsername("1Hello"));
    }

    @Test
    public void testChars(){
        Assert.assertFalse(isValidUsername("afhsk()fg"));
        Assert.assertFalse(isValidUsername("helloW@rld"));
        Assert.assertFalse(isValidUsername("^elloW"));
        Assert.assertTrue(isValidUsername("hello_World"));

    }
}
