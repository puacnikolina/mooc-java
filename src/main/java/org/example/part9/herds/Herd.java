package org.example.part9.herds;

import java.util.ArrayList;
import java.util.List;

public class Herd implements Movable{

    private List<Movable> organisms;

    public Herd(){
        this.organisms = new ArrayList<>();
    }

    public void addToHerd(Movable movable){
        this.organisms.add(movable);
    }

    @Override
    public void move(int dx, int dy) {
        for(Movable o : organisms){
            o.move(dx,dy);
        }
    }

    @Override
    public String toString() {
        String res = "";
        for(Movable o : organisms){
            res += o.toString() + "\n";
        }
        return res;
    }
}
