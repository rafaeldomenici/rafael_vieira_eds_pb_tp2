package br.com.infnet.pb_tp2.pages;

import br.com.infnet.pb_tp2.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ProductCard extends BasePage {
    final WebElement root;
    public ProductCard(WebDriver driver, WebElement root) {
        super(driver);
        this.root = root;
    }
    public String nome(){
        return root.findElement(By.cssSelector(".productinfo p")).getText();
    }
    public String preco() {
        return root.findElement(By.tagName("h2")).getText();
    }
    public void adicionarNoCarrinho() throws InterruptedException {
        Actions actions = new Actions(driver);
        actions.moveToElement(root).perform();
        Thread.sleep(5000);
        root.findElement(By.cssSelector("a.btn.btn-default.add-to-cart")).click();
    }
    public void removerNoCarrinho(){
        root.findElement(By.cssSelector("button.btn.btn_secondary.btn_small.btn_inventory")).click();
    }
}

