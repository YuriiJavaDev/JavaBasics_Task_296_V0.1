package com.yurii.pavlenko.app;

import com.yurii.pavlenko.animal.dog.Dog;

/**
 * Entry point for demonstrating simple inheritance with a virtual pet.
 */
public class PetLauncherApp {

    public static void main(String[] args) {
        // Create a specific Dog object
        Dog bobik = new Dog();

        // Assign a value to the inherited petName field
        bobik.petName = "Bobik";

        // Call the inherited eat() method
        bobik.eat();
    }
}