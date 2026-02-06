package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderConfirmPage {

    private WebDriver driver;
    //окно подтверждения
    private By confirmModal = By.xpath("//div[@class = 'Order_Modal__YZ-d3']");
    //текст в окне
    private By comfirmModalText = By.xpath("//div[@class = 'Order_ModalHeader__3FDaJ']");

    //кнопки в окне
    public By getConfirmButtonByText(String text) {
        return By.xpath(String.format("//button[contains(@class, 'Button_Button__ra12g') and contains(text(), '%s')]", text));
    }


    public OrderConfirmPage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitConfirmOrderModal(){
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until( driver -> (ExpectedConditions.presenceOfElementLocated(confirmModal)));
    }

    public void clickConfirmButton(String name) {
       driver.findElement(getConfirmButtonByText(name)).click();
    }

    public void checkConfirmModalText(String text) {
        assertEquals(text, driver.findElement(comfirmModalText).getText().strip());
    }
}
