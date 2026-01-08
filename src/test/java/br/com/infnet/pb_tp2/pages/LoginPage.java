package br.com.infnet.pb_tp2.pages;

import br.com.infnet.pb_tp2.core.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class LoginPage extends BasePage {
    private static final String URL = "https://automationexercise.com/login";
    private final Header header;
    private final By nome = By.name("name");
    private final By password = By.name("password");
    private final By emailCriar = By.cssSelector("input[data-qa='signup-email']");
    private final By emailLogar = By.cssSelector("input[data-qa='login-email']");
    private final By botaoLogin = By.cssSelector("button[data-qa='login-button']");
    private final By botaoSignUp = By.cssSelector("button[data-qa='signup-button']");
    private final By msgErroLogin = By.cssSelector(".login-form p");


    public LoginPage(WebDriver driver) {
        super(driver);
        header = new Header(driver);
    }

    public Header getHeader() {
        return header;
    }
    public LoginPage abrir(){
        driver.get(URL);
        return this;
    }
    public LoginPage preencherNome(String nome) {
        type(this.nome, nome);
        return this;
    }

    public LoginPage preencherSenha(String senha) {
        type(this.password, senha);
        return this;
    }

    public LoginPage preecherEmailCriarConta(String email) {
        System.out.println();
        type(this.emailCriar, email);
        return this;
    }

    public LoginPage preencherEmailLogin(String email) {
        type(this.emailLogar, email);
        return this;
    }

    public void submeterLoginErrado(){
        click(botaoLogin);
    }

    public void logarComSucesso(){
        click(botaoLogin);
    }
    public void signUpErrado(){
        click(botaoSignUp);
    }
    public SignUpPage signUpComSucesso(){
        click(botaoSignUp);
        return new SignUpPage(driver);
    }

    public WebElement obterMsgErroLogin() {
        return $(msgErroLogin);
    }


}
