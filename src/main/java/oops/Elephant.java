package oops;

import common.AnimalCommon;

import java.util.Scanner;

public class Elephant extends AnimalCommon {

    public double trunkLength;
    public double energy = 100;


    public Elephant() {
        Scanner sc = new Scanner(System.in);
        readAnimalData();
        System.out.print("Enter trunk length: ");
        this.trunkLength = sc.nextDouble();
    }


    @Override
    public void sound() {
        System.out.println("Elephant trumpets loudly ");
        super.sound();
    }


    public void sprayWater() {

        System.out.println(name + " sprays water using its " + trunkLength + "m trunk");
    }


    public double work(int hours) {
        double energyLoss = hours * age * 0.5;
        energy -= energyLoss;
        return energy;
    }


    public double work(int hours, double loadKg) {
        double energyLoss = (hours * age * 0.5) + (loadKg * 0.8);
        energy -= energyLoss;
        return energy;
    }


    public boolean work(int hours, double loadKg, boolean isHotDay) {
        double energyLoss = (hours * age * 0.5) + (loadKg * 0.8);
        if (isHotDay) {
            energyLoss += 20;
        }
        energy -= energyLoss;
        return energy > 0;
    }

    @Override
    public double dailyFoodRequirement() {
        return 5 * age;
    }

    public void add(){
        int a=5;
        int b=10;
        System.out.println(a+b);
    }


    public static void main(String[] args) {
//        Elephant E=new Elephant();

//        add();
    }


}
