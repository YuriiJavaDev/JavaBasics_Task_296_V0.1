package com.yurii.pavlenko.animal;

/**
 * Base class representing a general animal with a name and basic actions.
 */
public class Animal {
    // Field for the pet's name, accessible by subclasses
    public String petName;

    /**
     * Common behavior for all animals to consume food.
     */
    public void eat() {
        System.out.println(petName + " eats.");
    }
}