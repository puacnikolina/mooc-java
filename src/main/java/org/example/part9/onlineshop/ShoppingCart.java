package org.example.part9.onlineshop;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private Map<String, Item> items;

    public ShoppingCart(){
        this.items = new HashMap<>();
    }

    public void add(String product, int price){
        if(items.containsKey(product)){
            items.get(product).increaseQuantity();
        }else{
            Item i = new Item(product,1,price);
            items.put(product,i);
        }
    }

    public int price(){
        int total = 0;
        for(Item i : items.values()){
            total += i.price();
        }
        return total;
    }

    public void print(){
        for(Item i : items.values()){
            System.out.println(i);
        }
    }

}
