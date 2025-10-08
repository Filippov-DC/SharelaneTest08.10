import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
public class ZipCodeTest {
    WebDriver driver;
    WebDriverWait wait;
    String registeredEmail;

    @BeforeMethod
    public void setup() {
        System.setProperty("webdriver.edge.driver", "C:\\Users\\danya\\Desktop\\msedgedriver\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.get("https://sharelane.com/cgi-bin/register.py");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void checkNegativeLoginTest() {
        driver.findElement(By.name("zip_code")).sendKeys("12345");
        driver.findElement(By.cssSelector("[value='Continue']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("first_name")));
        driver.findElement(By.name("first_name")).sendKeys("Ivan");
        driver.findElement(By.name("last_name")).sendKeys("Ivanov");
        driver.findElement(By.name("email")).sendKeys("ivan" + System.currentTimeMillis() + "@mail.com");
        driver.findElement(By.name("password1")).sendKeys("password");
        driver.findElement(By.name("password2")).sendKeys("password");
        driver.findElement(By.cssSelector("[value='Register']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/center/table/tbody/tr[6]/td/table/tbody/tr[4]/td/table/tbody/tr[1]/td[2]/b")));
        registeredEmail = driver.findElement(
                By.xpath("/html/body/center/table/tbody/tr[6]/td/table/tbody/tr[4]/td/table/tbody/tr[1]/td[2]/b")).getText();
        driver.findElement(By.xpath("/html/body/center/table/tbody/tr[1]/td/table/tbody/tr/td[1]/a")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        driver.findElement(By.name("email")).sendKeys(registeredEmail);
        driver.findElement(By.name("password")).sendKeys("password");
        driver.findElement(By.cssSelector("[value='Login']")).click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void checkPositiveLoginTest() {
        driver.findElement(By.name("zip_code")).sendKeys("12345");
        driver.findElement(By.cssSelector("[value='Continue']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("first_name")));
        driver.findElement(By.name("first_name")).sendKeys("Ivan");
        driver.findElement(By.name("last_name")).sendKeys("Ivanov");
        driver.findElement(By.name("email")).sendKeys("ivan" + System.currentTimeMillis() + "@mail.com");
        driver.findElement(By.name("password1")).sendKeys("password");
        driver.findElement(By.name("password2")).sendKeys("password");
        driver.findElement(By.cssSelector("[value='Register']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/center/table/tbody/tr[6]/td/table/tbody/tr[4]/td/table/tbody/tr[1]/td[2]/b")));
        registeredEmail = driver.findElement(
                By.xpath("/html/body/center/table/tbody/tr[6]/td/table/tbody/tr[4]/td/table/tbody/tr[1]/td[2]/b")).getText();
        driver.findElement(By.xpath("/html/body/center/table/tbody/tr[1]/td/table/tbody/tr/td[1]/a")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        driver.findElement(By.name("email")).sendKeys(registeredEmail);
        driver.findElement(By.name("password")).sendKeys("1111");
        driver.findElement(By.cssSelector("[value='Login']")).click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void CheckZipCodeNegativeTest() {
        driver.findElement(By.name("zip_code")).sendKeys("1234");
        driver.findElement(By.cssSelector("[value='Continue']")).click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}