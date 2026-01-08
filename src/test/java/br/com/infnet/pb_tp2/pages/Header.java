package br.com.infnet.pb_tp2.pages;


import br.com.infnet.pb_tp2.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Header extends BasePage {

    By home = By.cssSelector("a[href='/']");
    By products = By.cssSelector("a[href='/products']");
    By viewCart = By.cssSelector("a[href='/view_cart']");
    By login = By.cssSelector("a[href='/login']");
    By testCases = By.cssSelector("a[href='/test_cases']");
    By apiList = By.cssSelector("a[href='/api_list']");
    By videoTutorials = By.cssSelector("a[href='https://www.youtube.com/c/AutomationExercise']");
    By contactUs = By.cssSelector("a[href='/contact_us']");
    By logout = By.cssSelector("a[href='/logout']");
    By deleteAccount = By.cssSelector("a[href='/delete_account']");
    public Header(WebDriver driver) {
        super(driver);
    }

    public void navegarHome() {
        click(home);
    }

    public void navegarProducts() {
        click(products);
    }

    public void navegarViewCart() {
        click(viewCart);
    }

    public void navegarLogin() {
        click(login);
    }
    public void navegarTestCases() {
        click(testCases);
    }
    public void navegarApiList() {
        click(apiList);
    }
    public void navegarVideoTutorials() {
        click(videoTutorials);
    }
    public void navegarContactUs() {
        click(contactUs);
    }
    public void navegarLogout() {
        click(logout);
    }
    public void navegarDeleteAccount() {
        click(deleteAccount);
    }
}
