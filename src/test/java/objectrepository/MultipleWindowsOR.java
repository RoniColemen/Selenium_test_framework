package objectrepository;

import org.openqa.selenium.By;

public class MultipleWindowsOR {

    public static final By openMultipleWindowsLink = By.xpath("//a[@href='/windows']");

    public static final By pageHeader =
            By.xpath("//div[@class='example']/h3[contains(.,'new window')]");

    public static final By newWindow = By.xpath("//a[contains(.,'Click Here')]");

    public static final By SiblingWindow =
            By.xpath("//div[@class='example']/h3[contains(.,'New Window')]");
}
