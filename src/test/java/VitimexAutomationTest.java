import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

class VitimexAutomationTest {
    @Test
    void moDuocTrangVitimex() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getenv().getOrDefault("CI", "false"))) {
            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        }
        WebDriver driver = new ChromeDriver(options);
        try {
            driver.get("https://caodang.fpt.edu.vn/");
            assertTrue(driver.getCurrentUrl().startsWith("https://caodang.fpt.edu.vn/"),
                    "Trình duyệt cần mở được trang CaoDangFPT");
        } finally {
            driver.quit();
        }
    }
}
