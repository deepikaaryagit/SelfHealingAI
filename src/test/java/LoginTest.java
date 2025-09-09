import ai.GloveHelper;
import ai.HealingDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest {
    WebDriver driver;
    HealingDriver healing;

    @BeforeClass
    public void setup() throws Exception {
        driver = new ChromeDriver();
        GloveHelper glove = new GloveHelper("src/main/resources/models/glove.6B.50d.txt");
        healing = new HealingDriver(driver, glove);
    }

    @Test
    public void testLoginHealing() {
        driver.get("https://www.saucedemo.com/");
        // Wrong locator, text mismatch — "Sign In" vs "Login"
        WebElement loginBtn = healing.findElement(By.id("wrong-id"), "Continue");
        Assert.assertNotNull(loginBtn);
        loginBtn.click();
    }

    @AfterClass
    public void teardown() {
        if (driver != null) driver.quit();
    }
}
