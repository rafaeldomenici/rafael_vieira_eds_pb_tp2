package br.com.infnet.pb_tp2.pages;

import br.com.infnet.pb_tp2.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class InventoryPage extends BasePage {
    private final Header header;
    private By inventoryItems = By.className("product-image-wrapper") ;

    public  InventoryPage(WebDriver driver) {
        super(driver);
        header = new Header(driver);
    }
    public Header getHeader() {
        return header;
    }
    public InventoryPage abrir(){
        driver.get("https://automationexercise.com/products");
        return this;
    }
    public List<ProductCard> produtos(){
        List<WebElement> produtos = $$(inventoryItems);
        System.out.println(produtos.size());
        List<ProductCard> list = produtos.stream()
                .map(el -> new ProductCard(driver, el)).toList();
        System.out.println("Produtos: " + list);
        return  produtos.stream()
                .map(el -> new ProductCard(driver, el)).toList();
    }
    public InventoryPage aguardarPagina(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryItems));
        return this;
    }
    public ProductCard produtoPorNome(String nome){
        return produtos().stream().filter(p -> p.nome().equalsIgnoreCase(nome))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado! " + nome));
    }
    public boolean carregou(){
        return !$$(inventoryItems).isEmpty();
    }


}
