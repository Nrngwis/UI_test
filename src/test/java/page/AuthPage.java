package page;


import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

// page_url = https://www.saucedemo.com/
public class AuthPage {

    private SelenideElement username = $("[data-test='username']");
    private SelenideElement password = $("[data-test='password']");
    private final SelenideElement loginButton = $("[data-test='login-button']");
    private SelenideElement error = $("[data-test='error']");
    private final SelenideElement openMenu = $("[data-test='open-menu']");
    private final SelenideElement logoutSidebarLink = $("[data-test='logout-sidebar-link']");

    public void logIn(String usernameValue, String passwordValue) {
        username.setValue(usernameValue);
        password.setValue(passwordValue);
        loginButton.click();
    }

    public SelenideElement getError() {
        return error;
    }

    public void openMenuClick(){
        openMenu.parent().click();
    }

    public void logoutSidebarLinkClick(){
        logoutSidebarLink.click();
    }

    public SelenideElement getLoginButton() {
        return loginButton;
    }
}