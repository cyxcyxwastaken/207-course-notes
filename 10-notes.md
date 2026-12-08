How to organise a program so different parts have different jobs.

1. Separate the important rules from technical details
   A program can be understood as a collection of policies: rules governing how inputs become outputs. These may express conditions that must hold before an operation, after it, or throughout execution.

High-level policies: core rules, far from input/output.
Low-level policies: details close to input/output, such as buttons, files, and networks.

The goal is to keep high-level policies independent of low-level details.

A library’s renewal rule should remain the same whether requests come from a website or a desktop application


10.1 Event-driven programming: a network of objects

Many programs wait for events, such as clicks or keystrokes, and respond when they occur. This is event-driven programming.

An event listener handles an event. It receives an event object containing information about what happened, such as which button was clicked. The listener then calls other methods to perform the requested operation.

For example:
1. The user clicks “Renew.”
2. An event listener runs.
3. The listener calls a method that handles renewal.
4. That method calls other objects to check rules and update information.

The running program therefore forms a network of interacting objects, connected through method calls.

| Concept | Role |
|---|---|
| **Call stack** | Tracks active method calls and where execution returns afterward. |
| **Heap** | Stores the objects involved in those calls. |

The listener starts the application’s response, and the calls it triggers build up on the stack. Supporting a new interaction means writing a listener and connecting it to the appropriate application behaviour.

An event listener represents a low-level policy, because it handles a particular form of user input.

10.2 Layers and coupling

A common way to organise software is to group code into layers because:

A change in one layer is less likely to affect other layers.
Developers usually need to modify fewer files for a particular change.
Separating work can reduce Git merge conflicts.
Classes within a layer tend to follow similar patterns, making them easier to understand.

A model represents the program’s domain data. For example, a Book class lets the program represent books as objects. Such domain objects are often called entities.

Entities should not depend on UI or database classes. For example, a Book should not need to know about a Swing button or a particular database implementation. This keeps the domain representation independent and easier to test.

10.3 MVC: Model View Controller

| Part | Responsibility |
|---|---|
| **Model** | Represents domain data and behaviour. |
| **View** | Displays information and receives user interactions. |
| **Controller** | Handles requests and coordinates changes to the Model. |

The user interacts with the View, creating an event.
Java calls an event listener in the View.
The View passes the request to the Controller.
The Controller manipulates the Model.
The Model obtains any necessary database information.
**The Model notifies the View that an update occurred.**
The Controller decides which screen to display.
**The View reads the Model through getters and updates the interface.**

For a library application, the View receives a renewal request, the Controller coordinates it, and the Model’s information changes. The View then displays the updated loan information.

Model and View interact between each other.

10.4 MVP: Model View Presenter: reduce coupling
Model and View are coordinated by the presenter, they do not depend directly on each other.

The user interacts with the View.
Java calls the View’s event listener.
The View passes the request to the Presenter.
The Presenter manipulates the Model.
The Model obtains any necessary database information.
**The Model informs the Presenter about the update.**
**The Presenter tells the View how to update the interface.**

| MVC in this chapter | MVP in this chapter |
|---|---|
| Model notifies View directly. | Model communicates with Presenter. |
| View reads updated Model information. | Presenter coordinates the View’s update. |

The Presenter therefore handles communication that, in the earlier MVC description, happened directly between the Model and View.

10.5 More fine-grained layered architectures

Architectures such as ports and adapters, onion, hexagonal, and Clean Architecture divide responsibilities further.
They all have a core domain layer, containing domain data and businesses logic:
- Business logic: rules like deciding whether a user can access a resource.
- Surrounding layers handle external concerns such as screens, databases...


CA has 4 layers:

| Layer | Contents | Policy level |
|---|---|---|
| **Entities** | Core domain data and rules | Highest |
| **Use Cases** | Application-specific rules for achieving user goals | Medium |
| **Interface Adapters** | Convert information between forms suitable for the inner logic and external parts | Lower |
| **Frameworks and Drivers** | Concrete UI and database technologies | Lowest |

Entities: Model
Application-specific operations belong to Use Cases.
Controllers, Presenters, and ViewModels belong to Interface Adapters.
The View and database technology belong to Frameworks and Drivers.

The level of a policy refers to its distance from the inputs and outputs.












