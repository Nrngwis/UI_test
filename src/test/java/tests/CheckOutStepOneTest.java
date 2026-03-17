package tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;
import page.CheckOutStepOnePage;
import page.MainPage;

import static com.codeborne.selenide.Condition.visible;

public class CheckOutStepOneTest extends BaseTest {

    MainPage mainPage = new MainPage();
    CheckOutStepOnePage orderPage = new CheckOutStepOnePage();


    @Test
    @Feature("Заказ")
    @Story("Оформление заказа")
    @Severity(SeverityLevel.BLOCKER)
    public void makingOrder() {
        mainPage.addAndGoToCart();
        orderPage.getCheckoutButton().click();
        orderPage.setOrderData();
        orderPage.getContinueButton().click();
        orderPage.getFinishButton().click();
        orderPage.getCheckoutCompleteContainer().shouldBe(visible);
        takeScreenshot();
    }
}
