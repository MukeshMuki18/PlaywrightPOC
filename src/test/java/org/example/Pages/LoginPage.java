package org.example.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginBtn;

    public LoginPage(Page page) {
        this.page = page;
        this.usernameInput = page.locator("#user-name");
        this.passwordInput = page.locator("#password");
        this.loginBtn = page.locator("#login-button");
    }

    public void navigate() {
        page.navigate("https://www.saucedemo.com");
    }

    public void login(String user, String pass) {
        usernameInput.fill(user);
        passwordInput.fill(pass);
        loginBtn.click();
    }

}
