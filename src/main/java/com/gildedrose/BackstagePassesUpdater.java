package com.gildedrose;

public class BackstagePassesUpdater implements ItemUpdater {
    @Override
    public void updateItem(Item item) {
       
        
        if(item.sellIn > 10){
            increaseQuality(item, 1);

        } else if (item.sellIn > 5) {
            increaseQuality(item, 2);
        } else if (item.sellIn >= 0) {
            increaseQuality(item, 3);
        } else {
            item.quality = 0;
        }
        item.sellIn--;

    }


    protected void increaseQuality(Item item, int amount) {
        item.quality = Math.min(50, item.quality + amount);
    }   
}
