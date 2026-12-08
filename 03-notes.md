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


┌─────────────────────────────────────────────────────────────────────┐
│                          A NEW CLASS                                │
│                                                                     │
│   [modifiers] class ClassName [extends Parent] [implements Iface]   │
│   {                                                                 │
│                                                                     │
│       ─────────────── 1. FIELDS (data) ───────────────              │
│       [access] [static] [final] Type name [= initialValue];         │
│       e.g.  private double radius;                                  │
│             private List<Shape> shapes = new ArrayList<>();         │
│                                                                     │
│       ───────────── 2. CONSTRUCTORS (build) ──────────              │
│       [access] ClassName([params]) {                                │
│           [super(...);]      ← build parent part first              │
│           this.field = param;  ← set own fields                     │
│       }                                                             │
│                                                                     │
│       ────────────── 3. METHODS (behavior) ───────────              │
│       [access] [static] [abstract] ReturnType name([params]) {      │
│           ...body...                                                │
│           [return value;]                                           │
│       }                                                             │
│                                                                     │
│       ───────────── 4. NESTED CLASSES (helpers) ──────              │
│       [private] [static] class Inner { ... }                        │
│                                                                     │
│   }                                                                 │
└─────────────────────────────────────────────────────────────────────┘


Instance/object: Thing built from a class. 
Field/Instance Variable/Instance Attribute: Variable inside a class
Constructor: Special method that builds an object when you use new.
Reference: Variable that points to an object

Circle c = new Circle(2);
//     ↑ this variable holds a REFERENCE to the Circle object

Interface: A contract, list of method signatures that implementing classes must provide

The only thing that makes a class abstract is:

You wrote abstract on it, or

It contains at least one abstract method.

Overloading = same method name, different parameters in the same class.

Printer p = new Printer();
p.print(5);          // → calls print(int)
p.print("hello");    // → calls print(String)
p.print(2, 3);       // → calls print(int, int)

Same call w diff inputs can be run.

Polymorphism = same method call, different behavior depending on which object it's called on.

Shape s1 = new Circle(...);
Shape s2 = new Rectangle(...);

s1.area();   // runs Circle's area()
s2.area();   // runs Rectangle's area()

