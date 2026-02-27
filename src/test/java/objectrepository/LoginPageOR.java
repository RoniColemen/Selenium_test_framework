package objectrepository;
import org.openqa.selenium.By;

public class LoginPageOR {
    public static final By formAuth = By.xpath("//a[contains(.,'Form Authentication')]");

    public static final By userName = By.xpath("//input[@id='username']");

    public static final By password = By.xpath("//input[@id='password']");

    public static final By loginBtn = By.xpath("//button[@type='submit']");

    public static final By errorMessage = By.xpath("//div[@id='flash']");

    public static final By secrureAreaTitle = By.xpath("//div[@class='example']/h2");
}

