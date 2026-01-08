package br.com.infnet.pb_tp2.pages;

import br.com.infnet.pb_tp2.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FormularioContatoPage extends BasePage {
    private final Header header;
    private static final String URL = "https://automationexercise.com/contact_us";
    private final By nome = By.name("name");
    private final By email = By.name("email");
    private final By assunto = By.name("subject");
    private final By mensagem = By.name("message");
    private final By submeter = By.name("submit");
    private final By mensagemSucesso = By.cssSelector("div.status.alert.alert-success");
    public FormularioContatoPage(WebDriver driver) {
        super(driver);
        header = new Header(driver);
    }
    public Header getHeader() {
        return header;
    }

    public FormularioContatoPage abrir(){
        driver.get(URL);
        return this;
    }

    public FormularioContatoPage preencherNome(String nome) {
        type(this.nome, nome);
        return this;
    }

    public FormularioContatoPage preencherEmail(String email) {
        type(this.email, email);
        return this;
    }

    public FormularioContatoPage preencherAssunto(String assunto) {
        type(this.assunto, assunto);
        return this;
    }

    public FormularioContatoPage preencherMensagem(String mensagem) {
        type(this.mensagem, mensagem);
        return this;
    }

    public FormularioContatoPage submeterFormulario() {
        click(submeter);
        return this;
    }

    public WebElement obterMensagemSucesso() {
        return $(mensagemSucesso);
    }
}
