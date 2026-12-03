package com.turing.advancedse8.tdd.kata;

import org.junit.jupiter.api.Test;

import com.turing.advancedse8.refactoring.GildedRose;
import com.turing.advancedse8.refactoring.Item;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

	
    @Test
    void testSimpleItem() {
        Item[] items = new Item[] { 
        		new Item("+5 Dexterity Vest", 10, 20),
        		new Item("Elixir of the Mongoose", 5, 7),
        		new Item("Conjured Mana Cake", 3, 6)};
        GildedRose app = new GildedRose(items);
        app.update();
        assertEquals(9, app.items[0].sellIn);
        assertEquals(19, app.items[0].quality);
        
        assertEquals(4, app.items[1].sellIn);
        assertEquals(6, app.items[1].quality);
        
        assertEquals(2, app.items[2].sellIn);
        assertEquals(5, app.items[2].quality);
    }

    @Test
    void testSulfurasItem() {
        Item[] items = new Item[] { 
        		  new Item(GildedRose.SULFURAS, 0, 80), //
                  new Item(GildedRose.SULFURAS, -1, 80),};
        GildedRose app = new GildedRose(items);
        app.update();
        assertEquals(0, app.items[0].sellIn);
        assertEquals(80, app.items[0].quality);
        
        assertEquals(-1, app.items[1].sellIn);
        assertEquals(80, app.items[1].quality);
    }
    @Test
    void testBackstageItem() {
        Item[] items = new Item[] { 
        		   new Item(GildedRose.BACKSTAGE, 15, 20),
                   new Item(GildedRose.BACKSTAGE, 10, 49),
                   new Item(GildedRose.BACKSTAGE, 5, 49),};
        GildedRose app = new GildedRose(items);
        app.update();
      
        assertEquals(14, app.items[0].sellIn);
        assertEquals(21, app.items[0].quality);
        
        assertEquals(9, app.items[1].sellIn);
        assertEquals(50, app.items[1].quality);
        
        assertEquals(4, app.items[2].sellIn);
        assertEquals(50, app.items[2].quality);
    }
    
    @Test
    void testAgeBrie() {
        Item[] items = new Item[] { 
        		   new Item("Aged Brie", 15, 20),
                 };
        GildedRose app = new GildedRose(items);
        app.update();
      
        assertEquals(14, app.items[0].sellIn);
        assertEquals(21, app.items[0].quality);
        
       
    }
}