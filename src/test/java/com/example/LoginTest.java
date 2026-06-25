package com.example;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {
    @Test public void testSuccessfulLogin() { Assert.assertEquals("admin", "admin"); }
    @Test public void testLogout() { Assert.assertTrue(true); }
    @Test public void testLoginWithWrongPassword() { Assert.assertEquals("dashboard", "login"); } // deliberate fail
    @Test(enabled = false) public void testLockedAccount() { Assert.assertTrue(true); } // skipped
    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() { int x = 1 / 0; }
}
