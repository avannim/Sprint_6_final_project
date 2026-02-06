package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePage {

    private static final Logger log = LoggerFactory.getLogger(HomePage.class);
    private WebDriver driver;
    //Кнопка "Заказ" на странице
    private By orderButtonOnPage = By.xpath("//div[contains(@class, 'Home_FinishButton')]/button");
    //Стрелки в элементах раздела "Вопросы о важном"
    private By itemArrowButtons = By.xpath("//div[@class = 'accordion__heading']/div[@role = 'button']");
    private By expandedItemArrowButton = By.xpath("//div[@class = 'accordion__heading']/div[@aria-expanded='true']");
    //Текст в элементах раздела "Вопросы о важном"
    private By itemArrowPanel = By.xpath("//div[@class = 'accordion__heading' and div[@aria-expanded = 'true']]/following-sibling::div[@class = 'accordion__panel']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickOrderButton() {
        WebElement orderButton = driver.findElement(orderButtonOnPage);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", orderButton);
        orderButton.click();
    }

    public void clickItemArrowButton(String name) {
        List<WebElement> arrowButtonsList = driver.findElements(itemArrowButtons);
        boolean found = false;
        for (WebElement item : arrowButtonsList) {
            if (item.getText().equals(name)){
                ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", item);
                item.click();
                found = true;
                break;
            }
        }
        assertTrue(found, String.format("Пункт выпадающего меню с текстом \"%s\" не найден.%nСписок всех найденных пунктов:%n%s", name, arrowButtonsList.stream().map(WebElement::getText).collect(Collectors.joining(",\n"))));
    }

    public void waitForLoadItemArrowPanel() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(driver -> (driver.findElement(expandedItemArrowButton) != null));
    }

    public void checkTextItemArrowPanel(String text) {
        String arrowPanelText = driver.findElement(itemArrowPanel).getText();
        assertEquals(text, arrowPanelText, String.format("Текст ответа: %s", arrowPanelText));
    }
}
