package br.com.infnet.pb_tp2.test;

import br.com.infnet.pb_tp2.core.BaseTest;
import br.com.infnet.pb_tp2.pages.LoginPage;
import br.com.infnet.pb_tp2.pages.SignUpPage;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class SignUpTest extends BaseTest {

    @Test
    void TesteCriarConta() throws InterruptedException {
        SignUpPage retorno = new LoginPage(driver).abrir().preencherNome("João")
                .preecherEmailCriarConta("joao123@gmail.com").signUpComSucesso();
        retorno.marcarTitleMr()
                .preencherSenhaSignUp("123")
                .preencherDia("2")
                .preencherMes("March")
                .preencherAno("1995")
                .marcarNewsletter()
                .preencherPrimeironome("João")
                .preencherUltimonome("Silva")
                .preencherEndereco("teste")
                .preencherPais("Canada")
                .preencherEstado("teste")
                .preencherCidade("teste")
                .preencherCodigoPostal("teste")
                .preencherTelefone("teste")
                .criarContaComSucesso();

        Thread.sleep(5000);
        assertThat(driver.getCurrentUrl(), equalTo("https://automationexercise.com/account_created") );

    }


    @Test
    void TesteLoginErrado() throws InterruptedException {
       LoginPage retorno = new LoginPage(driver).abrir();

        Thread.sleep(5000);
        retorno.preencherEmailLogin("xyz@gmail.com");
        Thread.sleep(5000);
        retorno.preencherSenha("123");
        Thread.sleep(5000);
        retorno.submeterLoginErrado();
        Thread.sleep(5000);
        String mensagemErro = retorno.obterMsgErroLogin().getText();
        Thread.sleep(5000);
        assertThat(mensagemErro, equalTo("Your email or password is incorrect!") );


    }


}
