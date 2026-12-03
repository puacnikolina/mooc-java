package org.example.part9.onlineshop;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Warehouse {

    private Map<String, Integer> products;
    private Map<String,Integer> stock;

    public Warehouse(){
        this.products = new HashMap<>();
        this.stock = new HashMap<>();
    }

    public void addProduct(String product, int price, int stock){
        this.products.put(product,price);
        this.stock.put(product,stock);
    }

    public int price(String product){
        if(products.keySet().contains(product)){
            return products.get(product);
        }
        return -99;
    }

    public int stock(String product){
        if(stock.keySet().contains(product)){
            return stock.get(product);
        }
        return 0;
    }

    public boolean take(String product){
        if(stock.keySet().contains(product)){
            int currentStock = stock.get(product);
            if(currentStock - 1 < 0){
                return false;
            }else{
                stock.put(product,currentStock - 1);
                return true;
            }
        }
        return false;
    }

    public Set<String> products(){
        return products.keySet();
    }
}
