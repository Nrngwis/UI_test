package page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

// page_url = https://www.saucedemo.com/inventory.html
public class MainPage {

    private final SelenideElement addBackpack = $("[data-test= 'add-to-cart-sauce-labs-backpack']");
    private final SelenideElement shoppingCartLink = $("[data-test='shopping-cart-link']");


    AuthPage authPage = new AuthPage();


    public void addAndGoToCart() {
        authPage.logIn("standard_user", "secret_sauce");
        addBackpack.click();
        shoppingCartLink.click();
    }
}