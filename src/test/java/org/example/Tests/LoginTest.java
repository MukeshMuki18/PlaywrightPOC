package org.example.Tests;

import org.example.Base.BaseClass;
import org.example.Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {

    @Test
    public void successfulLogin(){
        LoginPage loginpage=new LoginPage(page);
        loginpage.navigate();
        loginpage.login("standard_user", "secret_sauce");
        Assert.assertTrue(page.url().contains("inventory"));
    }
}
