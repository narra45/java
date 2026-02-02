package oops;

import common.AnimalCommon;

public class Donkey extends AnimalCommon {

    public double stamina;

    // Constructor
    public Donkey(String name, int age, String color, double stamina) {
        super(name, age, color);
        this.stamina = stamina;
    }


    @Override
    public void sound() {
        System.out.println(name + " says Hee-Haw ");
        super.sound();
    }


    public void carryLoad(int weight ) {
        System.out.println(name + " carries " + weight + " kg load");
        System.out.println(name + " stamina is "+ stamina);
    }

    public void carryLoad(int weight, int distance) {
        System.out.println(name + " carries " + weight + " kg for " + distance + " km");
    }


    public double work(double load, double distance) {
        double energy = load * 1.2 + distance * 2;
        if (distance > 20) energy += 10;
        return energy;
    }

    @Override
    public double dailyFoodRequirement() {
        return 1.5 * age;
    }
}
