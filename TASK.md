### Imagine you're creating a simple virtual pet. Each animal in your system should have a name and be able to eat.

#### - Start with a base Animal class with a String petName field for the name. Add a void eat() method that prints "<pet name> eats."

#### - Now create a more specific pet type—a Dog. This Dog class should inherit all the basic characteristics and actions from Animal.

#### - In your main method, create a Dog object. Name it "Bobik" by assigning this value to the petName field. Then ask "Bobik" to eat by calling the eat() method. Your program should display "Bobik eats."

```java
public class Solution {
public static void main(String[] args) {
    // Create a dog—a specific pet that inherits everything from Animal
    Dog bobik = new Dog();

    // Set the pet's name by assigning a value to the petName field
    bobik.petName = "Bobik";

    // Ask the pet to eat — the method is inherited from Animal
    bobik.eat();
    }
}
```