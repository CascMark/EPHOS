package model;

public class Item {

    public String rarity;
    public String name;

    public Item(String rarity, String name){
        this.rarity = rarity;
        this.name = name;
    }

    @Override
    public String toString(){
        String str = "";
        str = str + name + rarity;
        return str;
    }
}
