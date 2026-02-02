package demo;

import common.AnimalCommon;

public class Cat {

    public AnimalCommon animalCommon;

    public Cat(AnimalCommon animalCommon) {
        this.animalCommon = animalCommon;
    }

    public void showDetails() {
        System.out.println("Cat Name: " + animalCommon.name +
                        ", Age: " + animalCommon.age +
                        ", Color: " + animalCommon.color
        );
    }


}
