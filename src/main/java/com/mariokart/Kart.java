package com.mariokart;

public abstract class Kart implements Valuable, Comparable<Kart>{

    // Create some properties that describe a kart
    private String name;
    private double basePrice;

    public Kart(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " (" + name + ") - Value: " + getValue() + " BasePrice: " + this.getBasePrice();
    }

    @Override
    public int compareTo(Kart someOtherKart){

        if(!this.getName().equalsIgnoreCase(someOtherKart.getName())){
            return this.getName().compareToIgnoreCase(someOtherKart.getName());
        }

        //if the names are the same then lets sort by price
        return Double.compare(this.getBasePrice(), someOtherKart.getBasePrice());


    }
}
