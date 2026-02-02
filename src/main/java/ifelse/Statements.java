package ifelse;

import common.AnimalCommon;

import java.util.Scanner;

public class Statements extends AnimalCommon {

    // Common variables
//    public String name;
//    public int age;
//    public double weight;

    public Statements() {
        readAnimalData();

//        inputdata();
    }

//    public void inputdata() {
//
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter your name");
//        this.name = sc.nextLine();
//        System.out.println("enter the age");
//        this.age = sc.nextInt();
//        System.out.println("enter the weight");
//        this.weight = sc.nextDouble();
//    }


    public void checkNamePresent() {
        if (name == null || name.isEmpty()) {
            System.out.println("Name is empty");
        } else {
            System.out.println("Name is present");
        }
    }


    public int checkNameLength() {
        if (name == null || name.isEmpty()) {
            System.out.println("Name is empty");
            return 0;

        } else if (name.length() >= 3) {
            System.out.println("Name length is valid");
            return name.length();
        } else {
            System.out.println("Name length is too short");
            return -1;
        }
    }


    public String checkNameCharacters() {
        if (name == null || name.isEmpty()) {
            return "Name is empty, cannot check characters";
        }

        if (name.matches("[A-Za-z]+")) {
            return "Name contains only letters";
        } else {
            return "Name contains invalid characters";
        }
    }

    public String checkNameCapital() {
        if (Character.isUpperCase(name.charAt(0))) {
            return "Name starts with capital letter";
        } else {
            return "Name does not start with capital letter";
        }
    }

    public String checkNameHasSpace() {
        if (name.contains(" ")) {
            return "Name contains space";
        } else {
            return "Name does not contain space";
        }
    }


    public void checkAgePositive(){
        if (age > 0) {
            System.out.println("Age is positive");
        } else {
            System.out.println("Age must be greater than zero");
        }
    }


    public boolean checkAgeRange() {
        if (age >= 1 && age <= 70) {
            return true;
        } else {
            System.out.println("Age is out of realistic range");
            return false;
        }
    }


    public String ageCategory() {
        if (age < 3) {
            return "Young animal";
        } else if (age <= 25) {
            return "Adult animal";
        } else {
            return "Old animal";
        }
    }


    public void checkWeightPositive() {
        if (weight > 0) {
            System.out.println("Weight is positive");
        } else {
            System.out.println("Weight must be positive");
        }
    }


    public boolean checkWeightRange() {
        if (weight <= 6000) {
            return true;
        } else {
            System.out.println("Weight exceeds realistic animal limit");
            return false;
        }
    }




    public void validate() {

        if (weight > 0) {

            if (weight <= 50) {
                System.out.println("Animal is lightweight");
            } else {
                System.out.println("Animal is heavyweight");
            }

        }
        else if (weight == 0) {

            if (true) {
                System.out.println("Weight cannot be zero");
            }

        }
        else {
            System.out.println("Invalid weight");
        }
    }


    public void validate( boolean hasId, boolean hasParentConsent) {


        if (age >= 18) {

            if (hasId) {
                System.out.println("Registration successful: Adult with valid ID");
            } else {
                System.out.println("Registration failed: ID required");
            }

        }

        else if (age >= 13) {

            if (hasParentConsent) {
                System.out.println("Registration successful: Teen with parent consent");
            }

        }

        else {
            System.out.println("Registration not allowed: Age below 13");
        }
    }






//    public static void main(String[] args) {
//
//        Statements animal = new Statements();
//
//        animal.checkNamePresent();
//        System.out.println(animal.checkNameLength());
//        System.out.println(animal.checkNameCharacters());
//        System.out.println(animal.checkNameCapital());
//        System.out.println(animal.checkNameHasSpace());
//
//        animal.validate();
//        animal.validate(24,true,true);
//
//        System.out.println();
//
//
//        animal.checkAgePositive();
//        System.out.println("Age valid range: " + animal.checkAgeRange());
//        System.out.println("Age category: " + animal.ageCategory());
//
//        System.out.println();
//
//
//        animal.checkWeightPositive();
//        System.out.println("Weight valid range: " + animal.checkWeightRange());
//        animal.validate();
//    }
}
