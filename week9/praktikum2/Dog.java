public class Dog extends Animal implements Swimmable {

    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " Wooi");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming!");
    }
}
