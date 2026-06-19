package week4;
abstract class Animal {

    abstract void makeSound();
}

class Dog extends Animal {

    void makeSound() {
        System.out.println("Woof Woof");
    }
}

class Cat extends Animal {

    void makeSound() {
        System.out.println("Meow Meow");
    }
}

class Cow extends Animal {

    void makeSound() {
        System.out.println("Moo");
    }
}

public class AnimalSounds {

    public static void main(String[] args) {

        Animal a1 = new Dog();
        Animal a2 = new Cat();
        Animal a3 = new Cow();

        a1.makeSound();
        a2.makeSound();
        a3.makeSound();
    }
}