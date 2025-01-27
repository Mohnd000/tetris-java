package se.liu.mohal172.labb3;


import se.liu.mohal172.labb1.Person;



 // Queue is a subclass of ListManipulator that represents a queue data structure.
 // It allows adding elements to the back (enqueue) and removing elements from the front (dequeue).

public class Queue extends ListManipulator
{

     //Constructs a Queue object with an empty list.

    public Queue() {
        super();
    }

     //Adds a person to the back of the queue.

    public void enqueue(Person person) {

        add(person);
    }

     // Removes and returns the person at the front of the queue.
     // Returns null if the queue is empty.

    public Person dequeue() {
        if (isEmpty()) {
            return null;
        } else {
            return remove(0);
        }
    }


}
