CONSTRUCTOR EXAMPLE SUPER()

public class Animal {
private String name;

    public Animal(String name) {
        this.name = name;
    }
}

public class Dog extends Animal {
private String breed;

    public Dog(String name, String breed) {
        super(name);        // <-- call the parent's constructor
        this.breed = breed;
    }
}


