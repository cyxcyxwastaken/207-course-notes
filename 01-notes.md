# Chapter 1: Introduction to Java

## 1.0 Running a Program

When we write code in Java or Python, the computer can't understand it directly.
The code must be translated into machine code before the hardware can execute it.

There are two ways to translate:

- **Interpretation**: The program is read and executed line-by-line by another
  program called an interpreter. (e.g., Python)
- **Compilation**: The whole program is translated into machine code ahead of time
  by a compiler, producing an executable file. (e.g., C)

Java uses a hybrid approach. The compiler (`javac`) translates source code into
**bytecode**. The Java Virtual Machine (JVM) then interprets and optimizes this
bytecode at runtime.

_So to run a Java program, we first compile it and then execute it._

We use Maven, a build system, to automate compiling. When we run a program in
IntelliJ, Maven compiles our `.java` files into `.class` bytecode, and then the
JVM executes it.

## 1.2. Computer Architecture
Applications run relying on the **operating system (OS)** to manage resources
and interact with hardware. It acts as a bridge between your program
and the physical computer.

C is compiled directly into machine code that runs on a specific OS.
So it is not portable as every OS has to re-run it.

Unlike python, we can run it with an interpreter. Or Java, that can be
run with a JVM. 

    - Applications
    ---------------
    Operating System
    ---------------
    Hardware

### 1.2.1 Virtual Machine Architecture
A VM is a software app that simulates a computer.
It provides an environment for running programs, regardless of the OS.

Java uses it for **portability**. _A program written for a VM can run
on any system that has the VM installed._
    
    - Applications
    ---------------
    Virtual Machine
    ---------------
    Operating System
    ---------------
    Hardware

This allows devs to write code once and run it anywhere. 
The VM itself worries about having the OS-specific details, so the
devs only worry about their code.

### 1.2.2 Java Architecture

Java's architecture is built around the JVM. 
Recall that when a Java source file is compiled, we get
a bytecode in .class file and then executed by the JVM. This means
the same .class file can run on Win, mac... as long as a JVM is installed.

    - Java Applications
    ---------------
    Java Virtual Machine (JVM)
    ---------------
    Operating System
    ---------------
    Hardware

## 1.1 First look at Java

How would we do ```print(7+5)``` in Java?

### 1.1.1 Defining classes
In Java no code can exist outside a class. There are no functions,
only methods. So if we want to evaluate and print ```7+5```, 
we define a class and a method to put the code in.

A class called ```Hello```:

```java
class Hello {
    // Methods will go here.
}
```
In Java we use curly braces to define code blocks. // means comment.

### 1.1.2 Defining methods
We need to put the code to print inside a method in our class.

In python we can run a single line of code at the shell
or we can run the entire module.
A module is a code that exists in a single file.
When we run it, the code executes from up to down.

But in Java, we don't have modules. Instead, 
everything is organized around classes. When executing a program in Java,
we execute a class.

A class may have multiple methods in it, and a special method called **main**
is the one being executed. This one is default.

It has to be defined like this so it is recognized as the special method:

``` java
class Hello { 
    public static void main(String[] args) {
        // The method body will go here.
    }
}
```

This is similar to ```if __name__ == '__main__':```
There is a shortcut to call it: psvm.

### 1.1.3 Printing things

In python we used ```print```, in Java we use a method called
```System.out.println```:
``` java
class Hello {
public static void main(String[] args) {
System.out.println(7 + 5);
}
}
```

- ```System``` is a built-in class, gives access to things in te system such as the console.
- ```out``` is a static data member defined in that class, it is an instance of
another class that has many methods for printing things, including ```println```.
Which is pronounced print line, it prints and creates a new line.

The **semicolon** is used when we end a statement.

## 1.2 Variables and Types
### 1.2.1 Flexible Python vs Strict Java
Java uses a statically typed system where type declarations are required and enforced by the compiler. This strict type checking ensures that we follow type contracts, helping catch many bugs at compile time and improving overall type safety.

### 1.2.2 Declaring Types
In Java, every value has a type, but so does every variable. We must specify a variable's type before assigning a value to the variable, and its type can never change. This is called declaring the variable.
```int i;```

Here we declare variable ```i``` to be of type ```int```. 
Java will remember you promised only to assign ```int``` to it.
Because you did not assign anything, Java assigned space for it but the default value is ```0```. And for class types it is ```null```. 


### 1.2.3 Declaration and Assignment
 We can also assign directly:
```int i = 42;```

### 1.2.4 Keeping track of our variables
Java keeps track of 4 things associated with each variable:
1. The var name, we provide it when we declare it.
2. The var type, ""
3. The memory space used to hold the value of the var.
4. The value of the var, which is given when assigning.

_Only the value can change_

### 1.2.5 Errors
#### 1.2.5.1 Didn't declare
When we use a variable that we didn't declare:
``` java
public static void main(String[] args) {
i = 42; --> int i=42;
}
```

This will give ```i cannot be resolved to a variable.```. Which means that Java
is trying to find a variable called ```i``` and can't.

#### 1.2.5.2 Assign value of the wrong type
When we assign the wrong type of value to a variable:
```java
public static void main(String[] args) {
    int i = 19.6;
}
```

Java gives the error: `"Type mismatch: cannot convert from double to int."`
(Type `double` is like `float` in Python.)




Primitive types hold the value itself:

int, double, boolean, char, long, and so on
The names start with a lowercase letter
The variable's box contains the actual value, like 14
They can never be null

Reference types (class types) hold a reference to an object:

String, StringBuilder, int[] (arrays), and classes you write yourself
The names usually start with a capital letter
The variable's box contains a reference like id29, which points to the object
They can be null, meaning "no object"

FOR STRING:
char c = s1.charAt(2);  // In Python: s1[2]
words.charAt

int age = 12;

String a = String.valueOf(age);     // "12"
String b = Integer.toString(age);   // "12"
String c = "" + age;                // "12"

