// 1. A class extends ONE class.
class Parent { }

class Child extends Parent { }


// 2. A class implements one or MORE interfaces.
interface Scorer {
    void shoot();
}

interface Defender {
    void tackle();
}

class Midfielder extends Parent implements Scorer, Defender {
    public void shoot() {
        System.out.println("Shooting");
    }

    public void tackle() {
        System.out.println("Tackling");
    }
}


// 3. An abstract class can implement interfaces
//    without implementing all their methods.
abstract class Player implements Scorer, Defender {
    public void stop() {
        System.out.println("Stopped");
    }
}

// A concrete subclass must supply the missing methods.
class Forward extends Player {
    public void shoot() {
        System.out.println("Shooting");
    }

    public void tackle() {
        System.out.println("Tackling");
    }
    // stop() is inherited from Player.
}


// 4. An interface extends one or MORE interfaces.
interface AllRounder extends Scorer, Defender { }


// NOT ALLOWED:
//
// class Child extends Parent1, Parent2 { }
// A class cannot extend multiple classes.
//
// class Child extends Scorer { }
// A class must IMPLEMENT an interface.
//
// class Child implements Parent { }
// A class must EXTEND a class.
//
// interface Ability extends Parent { }
// An interface cannot extend a class.
//
// interface Ability implements Scorer { }
// An interface EXTENDS other interfaces.


//Abstract classes can't be directly created, and there
// are methods without implementations: Abstract methods. A
// method without an implementation specifies what must
// be available, while leaving a concrete class to define how it works


//Interfaces cant create new objects, dont have instance fields,
// or constructor. Just like abstract class, can have methods with
// and without implementations.

// 1. A class extends ONE class.
class Parent { }

class Child extends Parent { }


// 2. A class implements one or MORE interfaces.
interface Scorer {
    void shoot();
}

interface Defender {
    void tackle();
}

class Midfielder extends Parent implements Scorer, Defender {
    public void shoot() {
        System.out.println("Shooting");
    }

    // concrete class must have an implementation of
    // every abstract method required by its interfaces.
    // either written in the class or inherited.
    public void tackle() {
        System.out.println("Tackling");
    }
}


// 3. An abstract class can implement interfaces
//    without implementing all their methods.
abstract class Player implements Scorer, Defender {
    public void stop() {
        System.out.println("Stopped");
    }
}

// A concrete subclass must supply the missing methods.
class Forward extends Player {
    public void shoot() {
        System.out.println("Shooting");
    }

    public void tackle() {
        System.out.println("Tackling");
    }
    // stop() is inherited from Player.
}


// 4. An interface extends one or MORE interfaces.
interface AllRounder extends Scorer, Defender { }


// NOT ALLOWED:
//
// class Child extends Parent1, Parent2 { }
// A class cannot extend multiple classes.
//
// class Child extends Scorer { }
// A class must IMPLEMENT an interface.
//
// class Child implements Parent { }
// A class must EXTEND a class.
//
// interface Ability extends Parent { }
// An interface cannot extend a class.
//
// interface Ability implements Scorer { }
// An interface EXTENDS other interfaces.