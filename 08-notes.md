The chapter is about turning a description of what a program should do
into a design you implement. 

1- Noun-verb analysis
A reviewer writes a review for a restaurant. Each restaurant has a name and neighbourhood.

Word                    Possible Design
Restaurant              Class  
Reviewer                Class
Review                  Class
Name, neighbourhood     Fields inside Restaurant
Writes a review         Responsibility that needs to be implemented

| Situation | Possible design | Why |
|---|---|---|
| Owners and reviewers share user information | Both extend `User` | They share fields and behaviour |
| A licensed restaurant has additional license information | `LicensedRestaurant extends Restaurant` | It is a specialised restaurant |
| Different restaurant types can offer takeout | They implement `Takeout` | Takeout is an ability that can apply across types |


2- Scenario walk-throughs
Manually walk through something the program must do

A reviewer creates a review.
The reviewer gives it to the restaurant.
The restaurant stores it.

This resembles code tracing, but you are tracing a proposed design, asking which object handles each step and where it gets the information it needs.

3- User stories
As a [role], I want to [goal], so that [benefit].
As a student, I want to reserve a study room so that my group has a place to meet.
| Example | Classification |
|---|---|
| “Manage all my room bookings” | Probably too broad: an **epic** with multiple goals |
| “Reserve an available study room” | A focused **user story** |
| “Build the booking form” | An **implementation task**, rather than a user goal |

4- Use cases
| Part | Example | Meaning |
|---|---|---|
| **Name** | Reserve a study room | The goal |
| **Primary actor** | Student | The external role pursuing the goal |
| **Preconditions** | Student is signed in and has selected a room and time | Facts already true before starting |
| **Trigger** | Student submits a reservation request | What starts the interaction |
| **Success outcome** | The reservation exists and confirmation is displayed | What must be true after success |


Main success scenario describes the usual successful path:
1. The student requests the reservation.
2. The system checks that the room is still available.
3. The system records the reservation.
4. The system displays confirmation.

An extension describes an alternative or failure at a particular step:
2a. The room is no longer available:
1. The system tells the student the room is unavailable.
2. No reservation is created.
3. The use case ends.

| Appropriate use-case step | Too much implementation detail |
|---|---|
| The student requests a reservation | The student clicks a blue Swing button |
| The system records the reservation | `BookingDAO.save()` inserts a database row |
| The system displays confirmation | `BookingPresenter` updates a label |


A **library** lets **members** _borrow_ **items**. 
Each **item** has a **title** and a unique **catalogue number**. 
**Books** can be borrowed for three weeks; 
**DVDs** can be borrowed for one week. 
Some **items** are **reference-only** and cannot be borrowed at all.
Members **log in** with a **member number** and _can place a hold_ 
on an **item** that is currently on **loan**. 
**Librarians** can _add new items_ to the **catalogue** 
and can _waive a member's_ **late** **fee**.

Classes:
- Library
- Members (Member number, late fee)
  - Borrow
  - Place a hold
- Catalogue
  - Item (Catalogue Number, title)
    - Borrowable (on loan, period is abstract)
      - Books
      - DVD
- Librarians
  - Add new items
  - Waive a members late fee

Books and DVD inherits everything from Item, Item is an abstract class.
Reference only items and borrowable ones are different in their instance attr
as they cant be borrowed so they do not have period of loan, no on loan status.

Books and DVDs have diff periods so they inherit an abstract 
method period from borrowable and each of them implement it for a diff period.
Member and librarian have in common that they can both:
- See the catalogue
- Remove a late fee(Librarian waives it and members pays it)












