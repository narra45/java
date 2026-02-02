package common;

import java.util.Scanner;

public class AnimalCommon {




    public String name;
    public int age;
    public String color;
    public String identity;
    public double weight;

    public AnimalCommon() {

    }


    public AnimalCommon(String name, int age, String color) {

        this.name = name;
        this.age = age;
        this.color = color;
    }


    public void readAnimalData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter animal name: ");
        this.name = sc.nextLine();

        System.out.print("Enter animal age: ");
        this.age = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter animal color: ");
        this.color = sc.nextLine();

        System.out.println("enter the weight");
        this.weight = sc.nextDouble();


    }


    public void sound() {
        System.out.println("it makes a generic animal sound");
    }


    public double dailyFoodRequirement() {
        return 2 * age;
    }


    public void printSummary() {
        System.out.println("Animal Summary:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Color: " + color);

    }
}
