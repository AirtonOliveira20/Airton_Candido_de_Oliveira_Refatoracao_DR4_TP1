package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;


class GildedRoseTest {   
    private static Item item(String name, int sellIn, int quality) {
    return new Item(name, sellIn, quality);
}


    @Test
    @DisplayName("Aged Brie aumenta a qualidade até no máximo 50")
    void agedBrieNuncaPassaQualidadeDe50() {
        Item produto = item("Aged Brie", 5, 10);

        new AgedBrieUpdater().updateItem(produto);

        assertEquals(4, produto.sellIn);
        assertEquals(50, produto.quality);
    }

    @Test
    @DisplayName("Backstage zera a qualidade após a data de venda")
     void backstageZeraAQualidadeAposDataDeVenda() {
        Item produto = item("Backstage passes to a TAFKAL80ETC concert", -1, 5);

        new BackstagePassesUpdater().updateItem(produto);

        assertEquals(-2, produto.sellIn);
        assertEquals(0, produto.quality);
    }

    @Test
    @DisplayName("Sulfuras não sofre alterações em sellIn ou quality")
     void sulfurasNaoSofreAlteracoes() {
        Item produto = new Item("Sulfuras, Hand of Ragnaros", 5, 50);

        new SulfurasUpdater().updateItem(produto);

        assertEquals(5, produto.sellIn);
        assertEquals(50, produto.quality);
    }

    @Test
    @DisplayName("Conjured perde qualidade 2x mais rápido que itens normais")
     void conjuredPerdeQualidadeDuasVezesMaisRapido() {
        Item produto = item("Conjured Mana Cake", 5, 10);

        new ConjuredItemUpdater().updateItem(produto);

        assertEquals(4, produto.sellIn);
        assertEquals(8, produto.quality);
    }

}


