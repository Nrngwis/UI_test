package tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;
import page.AuthPage;
import page.ProductPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ProductPageTest extends BaseTest {

    AuthPage authPage = new AuthPage();
    ProductPage productPage = new ProductPage();


    @Test
    @Feature("Товары")
    @Story("Просмотр товара")
    @Severity(SeverityLevel.NORMAL)
    public void oneProductView() {
        authPage.logIn("standard_user", "secret_sauce");
        productPage.getBackpackImgInventory().click();
        productPage.getBackpackImg().shouldBe(visible);
        takeScreenshot();
    }

}
