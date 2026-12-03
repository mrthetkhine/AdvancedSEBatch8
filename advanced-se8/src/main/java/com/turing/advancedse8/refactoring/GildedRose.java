package com.turing.advancedse8.refactoring;

/*
 * All items have a SellIn value which denotes the number of days we have to sell the item
	All items have a Quality value which denotes how valuable the item is
	At the end of each day our system lowers both values for every item
	Pretty simple, right? Well this is where it gets interesting:
	
	Once the sell by date has passed, Quality degrades twice as fast
	The Quality of an item is never negative
	“Aged Brie” actually increases in Quality the older it gets
	The Quality of an item is never more than 50
	“Sulfuras”, being a legendary item, never has to be sold or decreases in Quality
	“Backstage passes”, like aged brie, increases in Quality as its SellIn value approaches;
	Quality increases by 2 when there are 10 days or less and by 3 when there are 5 days or less but
	Quality drops to 0 after the concert
 * */
class NormalItem extends Item
{ 
	public NormalItem(Item item)
	{
		super(item.name,item.sellIn,item.quality);
	}
	
	void incQuality() {
		if (this.quality < GildedRose.QUALITY_UPPER_LIMIT) {
			this.quality ++;
		}
	}
	void update()
	{
		if(this.quality>0)
		{
			this.quality--;
		}
		this.sellIn--;
	}
}
class AgedBrieItem extends NormalItem
{
	public AgedBrieItem(Item item)
	{
		super(item);
	}
	void update()
	{
		
		this.incQuality();
		this.sellIn--;
		if (this.sellIn < 0)
		{
			this.incQuality();
		}
	}
}
class BackStageItem extends NormalItem
{
	public BackStageItem(Item item)
	{
		super(item);
	}
	void update()
	{
		
		
		this.incQuality();
		if (this.sellIn < 11) {
            this.incQuality();
        }

        if (this.sellIn < 6) {
        	this.incQuality();
        }
        this.sellIn--;
        if(this.sellIn <0)
        {
        	this.quality = 0;
        }
		
	}
}
class SulfurasItem extends NormalItem
{
	public SulfurasItem(Item item)
	{
		super(item);
	}
	void update()
	{
		
		
	}
}
public class GildedRose {
    public static final int QUALITY_UPPER_LIMIT = 50;
	public static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    public static final String BACKSTAGE = "Backstage passes to a TAFKAL80ETC concert";
    public static final String AGED_BRIE = "Aged Brie";
	public Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }
    NormalItem createItem(Item item)
    {
    	if(item.name.equals(AGED_BRIE))
    	{
    		return new AgedBrieItem(item);
    	}
    	else if(item.name.equals(BACKSTAGE))
    	{
    		return new BackStageItem(item);
    	}
    	else if(item.name.equals(SULFURAS))
    	{
    		return new SulfurasItem(item);
    	}
    	else
    	{
    		return new NormalItem(item);
    	}
    }

    public void update() {
    	for(int i=0;i< items.length;i++)
    	{
    		this.items[i] = this.createItem(this.items[i]);
    	}
        for (Item item: this.items) {
        	
        	NormalItem normal =(NormalItem)item;
        	normal.update();
        }
    }

	
}