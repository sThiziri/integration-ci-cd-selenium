
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    private WebDriver driver;
    private By usernameBy = By.id("user-name");
    private By passwordBy = By.id("password");
    private By loginButtonBy = By.id("login-button");
    private By errorMessageBy = By.cssSelector("[data-test='error']");

    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Tag("TC-001")
    @DisplayName("TC-001 cas parfait")
    @Test
    public void test1() throws InterruptedException {
        // ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless=new");
        // WebDriver driver = new ChromeDriver(options);

        // recuperer l'element username et saisir le username
        WebElement usernameElement = driver.findElement(usernameBy);
        usernameElement.sendKeys("standard_user");

        // recuper l'element password et saisir le password
        WebElement passwordElement = driver.findElement(passwordBy);
        passwordElement.sendKeys("secret_sauce");

        // recuperer le buton login et clique la dessu
        WebElement loginElement = driver.findElement(loginButtonBy);
        loginElement.click();

        // WebElement erreur = driver.findElement(errorMessageBy);

        // verifier que je suis sur mon dashboard
        String currentURL = driver.getCurrentUrl();

        assertEquals("https://www.saucedemo.com/inventory.html", currentURL);
        // assertEquals("Epic sadface: Username and password do not match any user in
        // this service", erreur.getText());

    }

    @Tag("TC-002")
    @DisplayName("TC-002 Username ou mot de passe incorrect")
    @Test
    public void test2() throws InterruptedException {
        // ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless=new");
        // WebDriver driver = new ChromeDriver(options);

        // recuperer l'element username et saisir le username
        WebElement usernameElement = driver.findElement(usernameBy);
        usernameElement.sendKeys("standard_user");

        // recuper l'element password et saisir le password
        WebElement passwordElement = driver.findElement(passwordBy);
        passwordElement.sendKeys("secret_saucce");

        // recuperer le buton login et clique la dessu
        WebElement loginElement = driver.findElement(loginButtonBy);
        loginElement.click();

        WebElement erreur = driver.findElement(errorMessageBy);

        // verifier que je suis sur mon dashboard
        String currentURL = driver.getCurrentUrl();

        assertEquals("Epic sadface: Username and password do not match any user in this service", erreur.getText());
    }

}
