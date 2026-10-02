# Chapter 2. Classes in java
## Monster class example

### Class and instance variables
An **instance variable** belongs to each object, so every object has its own copy. 
A **class variable** belongs to the class, so there is one copy shared by all objects. 
You make a class variable by adding the keyword static, for example, the population would
be smth that increments with all the monsters every time we create one. So it does not make sense
for it to be individual.
![img.png](img.png)

_Class variables_

_private_ **static** int **_population_** = 0

_Instance Variables_

_private_ int **_size_**
_private_ String **_name_**
_private_ Monster[] **_belly_** --> notice how this monster will have other monsters in his belly.
_private_ int **_fullness_**


### Representation invariants

Say what has to be true before and after the call.


### Constructors

Has the same name as the class and no return type. 
Called when an instance of the class is created with new.

We can have different ones and Java chooses the one that fits best.

new Monster("Grok", 21, 3);   // calls the 3-argument constructor
new Monster();                // calls the no-argument constructor

### Regular methods

#### Defining methods
Must have a return type declared, if nothing returns we specify "void".

### Overloading
The method name grow is overloaded because it can refer to either of the two methods defined
below. Java can tell which method we mean by looking at the number and type of args provided.

One of its uses is that it provides the option of using default values for arguments.

_EXAMPLE_
Grow the monster.

public void grow(int factor) {
this.size = this.size * factor;
}

or 

public void grow() {
/*
Again, we call the other "grow" method to do the work. This method
would be one line long either way, but it is still smart to not
repeat the code here.
*/
grow(2);
}

### Accessibility modifiers
![img_1.png](img_1.png)

The philosophy in Java is to make everything
private (both variables and methods) unless you have a good reason not
to.




