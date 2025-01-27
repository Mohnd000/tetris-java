package se.liu.mohal172.labb3;


import se.liu.mohal172.labb1.Person;

import java.util.ArrayList;


//Stack is a subclass of ListManipulator that represents a stack data structure.
 // It allows pushing elements onto the top of the stack and popping elements from the top.

public class Stack extends ListManipulator
{





     // Pushes a person onto the top of the stack.

    public void push(Person person) {
        add(person);
    }


     // Pops and returns the person from the top of the stack.
     // Returns null if the stack is empty.

    public Person pop() {
        if (isEmpty()) {
            return null;
        } else {
            return remove(size() - 1);
        }
    }


}
