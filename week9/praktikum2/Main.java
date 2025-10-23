public class Main {
    public static void main(String[] args) {
        Duck duck = new Duck("Donald");
        Dog dog = new Dog("Doggy");

        duck.makeSound();
        duck.eat();
        duck.fly();
        duck.swim();

        System.out.println();

        dog.makeSound();
        dog.eat();
        dog.swim();
    }
}
