package model;

import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;

public class Inventory implements Iterable<Item>{

    public List<Item> inv = new LinkedList<>();

    public  Inventory(){}

    public Iterator<Item> iterator(){
        return inv.iterator();
    }

    public String show(){
        String inventory_status = "";
        Iterator<Item> iterator = inv.iterator();
        while(iterator.hasNext()){
            inventory_status = inventory_status + iterator.next();
        }
        return inventory_status.toString();
    }

    @Override
    public String toString(){
        String str = "";
        int index = 1;
        for(Item item : inv){
            if(item != null){
                str = str + index + item.toString() + "\n";
            }
        }
        return str;
    }
}
