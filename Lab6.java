package pac1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Lab6 {

public static void main(String[] args) {

    WebDriver driver = new ChromeDriver();

    driver.manage().window().maximize();

    driver.get("https://tutorialsninja.com/demo/");

    driver.findElement(By.linkText("My Account")).click();

    driver.findElement(By.linkText("Login")).click();

    WebElement email =
            driver.findElement(By.id("input-email"));

    email.sendKeys("tb9395008@gmail.com");

    WebElement password =
            driver.findElement(By.id("input-password"));

    password.sendKeys("Password123");

    driver.findElement(By.xpath("//input[@value='Login']")).click();

    WebElement accountHeading =
            driver.findElement(By.xpath("//h2[text()='My Account']"));

    if (accountHeading.isDisplayed()) {
        System.out.println("PASS : Login Successful");
    } else {
        System.out.println("FAIL : Login Failed");
    }

    driver.findElement(By.linkText("Components")).click();

    driver.findElement(By.linkText("Monitors")).click();

    WebElement showDropdown =
            driver.findElement(By.id("input-limit"));

    Select showSelect =
            new Select(showDropdown);

    showSelect.selectByVisibleText("25");

    WebElement firstAddToCart =
            driver.findElement(
                    By.xpath("(//button[contains(@onclick,'cart.add')])[1]"));

    firstAddToCart.click();

    driver.findElement(By.linkText("Apple Cinema 30\"")).click();

    driver.findElement(By.linkText("Specification")).click();

    WebElement specification =
            driver.findElement(By.id("tab-specification"));

    if (specification.isDisplayed()) {
        System.out.println("PASS : Specification Details Displayed");
    } else {
        System.out.println("FAIL : Specification Details Not Displayed");
    }

    driver.findElement(
            By.xpath("//button[contains(@onclick,'wishlist.add')]"))
            .click();

    WebElement wishlistMessage =
            driver.findElement(By.cssSelector(".alert-success"));

    String actualWishlistMessage =
            wishlistMessage.getText();

    if (actualWishlistMessage.contains("Apple Cinema 30")) {
        System.out.println(
                "PASS : Apple Cinema 30 Added To Wishlist");
    } else {
        System.out.println(
                "FAIL : Wishlist Message Not Verified");
    }

    WebElement searchBox =
            driver.findElement(By.name("search"));

    searchBox.clear();

    searchBox.sendKeys("Mobile");

    driver.findElement(
            By.xpath("//button[contains(@class,'btn-default')]"))
            .click();

    WebElement descriptionCheckbox =
            driver.findElement(By.id("description"));

    if (!descriptionCheckbox.isSelected()) {
        descriptionCheckbox.click();
    }

    driver.findElement(
            By.xpath("//button[contains(@class,'btn-default')]"))
            .click();

    driver.findElement(By.linkText("HTC Touch HD")).click();

    WebElement quantity =
            driver.findElement(By.id("input-quantity"));

    quantity.clear();

    quantity.sendKeys("3");

    driver.findElement(By.id("button-cart")).click();

    WebElement cartMessage =
            driver.findElement(By.cssSelector(".alert-success"));

    String actualCartMessage =
            cartMessage.getText();

    if (actualCartMessage.contains("HTC Touch HD")) {
        System.out.println(
                "PASS : HTC Touch HD Added To Shopping Cart");
    } else {
        System.out.println(
                "FAIL : HTC Touch HD Cart Message Not Verified");
    }

    driver.findElement(By.linkText("View Cart")).click();

    WebElement cartProduct =
            driver.findElement(By.linkText("HTC Touch HD"));

    if (cartProduct.isDisplayed()) {
        System.out.println(
                "PASS : HTC Touch HD Present In Cart");
    } else {
        System.out.println(
                "FAIL : HTC Touch HD Not Present In Cart");
    }

    driver.findElement(By.linkText("Checkout")).click();

    driver.findElement(By.linkText("My Account")).click();

    driver.findElement(By.linkText("Logout")).click();

    WebElement logoutHeading =
            driver.findElement(
                    By.xpath("//h1[text()='Account Logout']"));

    String actualLogoutHeading =
            logoutHeading.getText();

    if (actualLogoutHeading.equals("Account Logout")) {
        System.out.println(
                "PASS : Account Logout Verified");
    } else {
        System.out.println(
                "FAIL : Account Logout Verification Failed");
    }

    driver.findElement(By.linkText("Continue")).click();

    driver.quit();
}


}