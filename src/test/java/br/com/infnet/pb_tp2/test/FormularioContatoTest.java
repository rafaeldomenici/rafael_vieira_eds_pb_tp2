package br.com.infnet.pb_tp2.test;

import br.com.infnet.pb_tp2.core.BaseTest;
import br.com.infnet.pb_tp2.pages.FormularioContatoPage;
import br.com.infnet.pb_tp2.pages.LoginPage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class FormularioContatoTest extends BaseTest {

    @Test
    void TesteFormularioContato() throws InterruptedException {
        FormularioContatoPage retorno = new FormularioContatoPage(driver).abrir()
                .preencherNome("João")
                .preencherEmail("fr@gmail.com")
                .preencherAssunto("teste")
                .preencherMensagem("teste")
                .submeterFormulario();
        Thread.sleep(5000);
        Alert alert = driver.switchTo().alert();
        alert.accept();
        Thread.sleep(5000);
        WebElement mensagemSucesso = retorno.obterMensagemSucesso();

        assertThat(mensagemSucesso.getText(), equalTo("Success! Your details have been submitted successfully."));

    }
}
