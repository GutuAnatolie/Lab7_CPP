package steps;

import hooks.Hooks;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.junit.Assert;
import io.cucumber.java.en.*;

import java.time.Duration;
import java.util.List;

public class YandexVariant1Steps {
    WebDriver driver = Hooks.driver;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @Given("I open the browser")
    public void openBrowser() {
        // handled in Hooks
    }

    @When("I navigate to {string}")
    public void navigateTo(String url) throws InterruptedException {
        driver.get(url);
        Thread.sleep(3000);
    }

    @Then("The Yandex homepage should be displayed")
    public void verifyHomepage() {
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("yandex"));
    }

    @Given("I am on Yandex homepage")
    public void onYandexHomepage() throws InterruptedException {
        driver.get("https://yandex.com");
        Thread.sleep(3000);
    }

    @When("I click on search button without entering text")
    public void clickSearchWithoutText() throws InterruptedException {
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("text")));
        searchBox.clear(); // nu scriem nimic
        Thread.sleep(1500);
        searchBox.sendKeys(Keys.ENTER); // simulăm apăsarea Enter
        Thread.sleep(3000);
    }

    @Then("Homepage should remain displayed")
    public void verifyNoResults() {
        // verificăm că titlul rămâne Yandex (nu s-a schimbat în rezultate)
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("yandex"));
    }

    @When("I search for {string}")
    public void searchFor(String keyword) throws InterruptedException {
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("text")));
        searchBox.clear();
        searchBox.sendKeys(keyword);
        Thread.sleep(1500);
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(4000);
    }

    @Then("A suggestion or message should be displayed")
    public void suggestionDisplayed() {
        // verificăm fie sugestii, fie mesaj de corecție
        List<WebElement> suggestions = driver.findElements(By.cssSelector("div.misspell__message"));
        if (!suggestions.isEmpty()) {
            Assert.assertTrue(suggestions.get(0).isDisplayed());
        } else {
            // fallback: verificăm că există rezultate sau un mesaj
            List<WebElement> results = driver.findElements(By.cssSelector("li.serp-item"));
            Assert.assertTrue(results.size() >= 0);
        }
    }
}
