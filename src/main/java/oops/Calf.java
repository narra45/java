package oops;

public class Calf extends Elephant {
    public boolean drinksMilk;

    public Calf(String name, int age, String color, double trunkLength) {
        readAnimalData();
        this.drinksMilk = age <= 2;
    }

    @Override
    public void sound() {
        System.out.println(name + " makes a soft baby elephant sound");
        super.sound();
    }

    @Override
    public double dailyFoodRequirement() {
        return age * 1.5;
    }

    public void play() {
        System.out.println(name + " is playing happily");
    }

    public void feed() {
        if (age <= 2) {
            System.out.println(name + " is drinking milk");
        } else {
            System.out.println(name + " is eating solid food");
        }
    }

    public void sprayWater() {
        System.out.println(name + " trying to sprays water using its " + trunkLength + "m trunk");
    }

}

