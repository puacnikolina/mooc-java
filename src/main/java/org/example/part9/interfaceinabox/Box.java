package org.example.part9.interfaceinabox;

import java.util.ArrayList;

public class Box implements Packable{

    private double maxCapacity;
    private ArrayList<Packable> items;

    public Box(double maxCapacity){
        this.maxCapacity = maxCapacity;
        this.items = new ArrayList<>();
    }

    public void add(Packable item){
        if(weight() + item.weight() <= maxCapacity){
            items.add(item);
        }
    }

    @Override
    public double weight() {
        double weight = 0;
        for(Packable i : items){
            weight += i.weight();
        }
        return weight;
    }

    @Override
    public String toString() {
        return "Box: " + items.size() + ", total weight: " + weight() + " kg";
    }
}
