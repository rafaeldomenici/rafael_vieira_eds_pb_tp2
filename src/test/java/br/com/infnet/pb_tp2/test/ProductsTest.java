package br.com.infnet.pb_tp2.test;

import br.com.infnet.pb_tp2.core.BaseTest;
import br.com.infnet.pb_tp2.pages.InventoryPage;
import br.com.infnet.pb_tp2.pages.ProductCard;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ProductsTest extends BaseTest {


    @Test
    void TesteAdicionar() throws InterruptedException {
        InventoryPage inventoryPage = new InventoryPage(driver).abrir();
        inventoryPage.scroll(500);
        inventoryPage.produtoPorNome("Blue Top").adicionarNoCarrinho();


    }
}
