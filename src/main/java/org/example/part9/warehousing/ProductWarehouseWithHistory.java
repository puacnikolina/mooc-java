package org.example.part9.warehousing;

public class ProductWarehouseWithHistory extends ProductWarehouse{

    ChangeHistory ch;
    public ProductWarehouseWithHistory(String productName, double capacity, double initialBalance){
        super(productName, capacity);
        this.ch = new ChangeHistory();
        super.addToWarehouse(initialBalance);
        ch.add(initialBalance);
    }


    public void addToWarehouse(double amount){
        super.addToWarehouse(amount);
        ch.add(super.getBalance());
    }

    public double takeFromWarehouse(double amount){
        double taken = super.takeFromWarehouse(amount);
        ch.add(super.getBalance());
        return taken;
    }

    public void printAnalysis(){
        System.out.println("Product: " + super.getName());
        System.out.println("History: " + ch.toString());
        System.out.println("Largest amount of product: " + ch.maxValue());
        System.out.println("Smallest amount of product:" + ch.minValue());
        System.out.println("Average: " + ch.average());
    }

    public String history(){
        return ch.toString();
    }
}
