package ai;
import org.openqa.selenium.*;
import java.util.List;

public class HealingDriver {
    private final WebDriver driver;
    private final GloveHelper glove;

    public HealingDriver(WebDriver driver, GloveHelper glove) {
        this.driver = driver;
        this.glove = glove;
    }

    public WebElement findElement(By primary, String expectedText) {
        try {
            return driver.findElement(primary);
        } catch (NoSuchElementException e) {
            System.out.println("Primary locator failed, trying AI healing...");
            List<WebElement> all = driver.findElements(By.xpath("//*"));
            WebElement best = null;
            double bestScore = -1;

            for (WebElement el : all) {
                String candidate = el.getText();
                if (candidate != null && !candidate.isBlank()) {
                    double score = glove.similarity(expectedText, candidate);
                    if (score > bestScore) {
                        bestScore = score;
                        best = el;
                    }
                }
            }

            if (best != null && bestScore > 0.6) {
                System.out.println("Healed: expected '" + expectedText +
                        "' ~ found '" + best.getText() + "' (sim=" + bestScore + ")");
                return best;
            }
            throw new NoSuchElementException("Not found even after AI healing.");
        }
    }
}


