
# Chapter 9: Design principles

Their shared goal is **low/loose coupling** (fewer dependencies between components) and **high cohesion** (keeping closely related behavior together).
> So basically, we do not want a class to have too many dependencies or responsibilities.

>_Ex:_
A->B->C->A, I wanna change C, but that changes B, but then we have to change A.

A class should not be too big (low cohesion) or too small(will need more coupling).

## 9.2. The SOLID principles

1. _Single responsibility principle_ (_super al revés_)(SRP): a class should have only one reason to change
2. _Open/closed principle_ (_open closed_)(OCP): a class should be open for extension but closed for modification
3. _Liskov substitution principle_ (_lisp_)(LSP): subclasses should be substitutable for their base classes
4. _Interface segregation principle_ (_l-isp_)(ISP): programmers should not be forced to write or rely on interface methods they do not use
5. _Dependency inversion principle_ (_dip_) (DIP): high-level modules should not depend on low-level modules. Both should depend on abstractions.

### 9.2.1. SRP
> a class should have only one reason to change

A class should have one reason to change, just like in a business each one has their function
so you will not go to design to ask for stats.

A small example
Suppose you have a UserProfile class that handles both displaying user information and saving it to a database. These are two separate reasons to change: UI changes and database changes. SRP suggests splitting this into two classes: one for display logic and one for data persistence logic.


### 9.2.2. OCP

> a class should be open for extension but closed for modification

Allow new behavior through extension without changing existing code.
Done using inheritance or interfaces. We can extend the class and override the constructor for the 
original class.

Problem: other people's code might depend on smth that you changed for another function.

### 9.2.3. LSP

> subclasses should be substitutable for their base classes

Formally, if S is a subtype of T, then objects of type S may be substituted for objects of type T, 
without altering any of the desired properties of the program.

> For example, you might have a FlyingBird subclass of Bird, 
> and then have Sparrow extend FlyingBird and Penguin extend Bird.
 
Java's final, Javadoc, throws (checked exceptions) supports this.

### 9.2.4. ISP

> programmers should not be forced to write or rely on interface methods they do not use

Keep interfaces focused so implementations and clients depend only on methods they need.

### 9.2.5. DIP:

> high-level modules should not depend on low-level modules

Core business logic and implementation details 
should depend on stable abstractions. So depend on interfaces, not implementations.

Without: ![img_2.png](img_2.png)
With: ![img_3.png](img_3.png)

**CHATGPT EXPLANATION**

DIP means **your main logic should depend on what something can do, rather than on one specific implementation.**

Imagine a `Manager` that tells a worker to work:

```java
class Manager {
    private Worker worker;
}
```

This manager depends directly on the concrete `Worker` class. If you introduce an unrelated `SuperWorker`, the manager cannot use it without changes.

Instead, define the capability the manager needs:

```java
interface IWorker {
    void work();
}
```

Both worker types implement it:

```java
class Worker implements IWorker {
    public void work() {
        System.out.println("Working");
    }
}

class SuperWorker implements IWorker {
    public void work() {
        System.out.println("Working faster");
    }
}
```

Now the manager depends on that interface:

```java
class Manager {
    private IWorker worker;

    Manager(IWorker worker) {
        this.worker = worker;
    }

    void manage() {
        worker.work();
    }
}
```

You can give it either kind of worker:

```java
new Manager(new Worker()).manage();
new Manager(new SuperWorker()).manage();
```

**The manager’s code stays the same** because all it needs is something that fulfills the `IWorker` contract.

It’s called dependency **inversion** because the implementation now depends on the abstraction too:

```text
Before: Manager → Worker

After:  Manager → IWorker ← Worker
                         ← SuperWorker
```

`Manager` contains the high-level logic. `Worker` and `SuperWorker` supply the implementation details. 
The interface lets them vary independently.


in the DIP/Clean Architecture context. When higher-level logic needs a lower-level service, it uses an interface defined in the inner layer.

For example:
- The Interactor needs to save a user.
- It depends on a Data Access Interface.
- The lower-level Database Access class implements that interface.
  So the Interactor can use database functionality without depending on database implementation details.