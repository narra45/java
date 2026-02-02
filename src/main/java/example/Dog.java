package example;

import common.AnimalCommon;

public class Dog {

    public AnimalCommon animalCommon;


    public Dog(AnimalCommon animalCommon) {
        this.animalCommon = animalCommon;
    }

    public void showDetails() {
        System.out.println("Dog Name: " + animalCommon.name +
                        ", Age: " + animalCommon.age +
                        ", Color: " + animalCommon.color
        );
    }

    public void guard() {


        animalCommon.identity="srikanth";
        System.out.println(animalCommon.identity);


        if (animalCommon.age >= 2) {
            System.out.println(animalCommon.name + " is guarding the house");
        } else {
            System.out.println(animalCommon.name + " is too young to guard");
        }
    }
}
