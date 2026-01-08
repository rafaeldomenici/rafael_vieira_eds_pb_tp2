package br.com.infnet.pb_tp2.pages;

import br.com.infnet.pb_tp2.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage extends BasePage {
    private final Header header;
    private final By titleMr = By.id("id_gender1");
    private final By titleMrs = By.id("id_gender2");
    private final By passwordSignUp = By.cssSelector("input[data-qa='password']");
    private final By dia = By.id("days");
    private final By mes = By.id("months");
    private final By ano = By.id("years");
    private final By newsletter = By.id("newsletter");
    private final By primeiroNome = By.id("first_name");
    private final By ultimoNome = By.id("last_name");
    private final By endereco = By.id("address1");
    private final By pais = By.id("country");
    private final By estado = By.id("state");
    private final By cidade = By.id("city");
    private final By codigoPostal = By.id("zipcode");
    private final By telefone = By.id("mobile_number");
    private final By botaoCriarConta = By.cssSelector("button[data-qa='create-account']");

    public SignUpPage(WebDriver driver) {

        super(driver);
        header = new Header(driver);
    }

    public Header getHeader() {
        return header;
    }

    public SignUpPage marcarTitleMr() {
        click(titleMr);
        return this;
    }

    public SignUpPage marcarTitleMrs() {
        click(titleMrs);
        return this;
    }

    public SignUpPage preencherSenhaSignUp(String senha) {
        type(this.passwordSignUp, senha);
        return this;
    }

    public SignUpPage preencherDia(String dia) {
        WebElement diaElemento = $(this.dia);
        Select select = new Select(diaElemento);
        select.selectByVisibleText(dia);
        return this;
    }

    public SignUpPage preencherMes(String mes) {
        WebElement mesElemento = $(this.mes);
        Select select = new Select(mesElemento);
        select.selectByVisibleText(mes);
        return this;
    }

    public SignUpPage preencherAno(String ano) {
        WebElement anoElemento = $(this.ano);
        Select select = new Select(anoElemento);
        select.selectByVisibleText(ano);
        return this;
    }

    public SignUpPage marcarNewsletter() {
        click(newsletter);
        return this;
    }

    public SignUpPage preencherPrimeironome(String primeiroNome) {
        type(this.primeiroNome, primeiroNome);
        return this;
    }

    public SignUpPage preencherUltimonome(String ultimoNome) {
        type(this.ultimoNome, ultimoNome);
        return this;
    }

    public SignUpPage preencherEndereco(String endereco) {
        type(this.endereco, endereco);
        return this;
    }

    public SignUpPage preencherPais(String pais) {
        WebElement paisElemento = $(this.pais);
        Select select = new Select(paisElemento);
        select.selectByVisibleText(pais);
        return this;
    }

    public SignUpPage preencherEstado(String estado) {
        type(this.estado, estado);
        return this;
    }

    public SignUpPage preencherCidade(String cidade) {
        type(this.cidade, cidade);
        return this;
    }

    public SignUpPage preencherCodigoPostal(String codigoPostal) {
        type(this.codigoPostal, codigoPostal);
        return this;
    }

    public SignUpPage preencherTelefone(String telefone) {
        type(this.telefone, telefone);
        return this;
    }



    public void criarContaErrada(){
        click(botaoCriarConta);
    }
    public void criarContaComSucesso(){
        click(botaoCriarConta);

    }

}
