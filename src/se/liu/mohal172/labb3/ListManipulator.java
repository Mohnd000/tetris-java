package se.liu.mohal172.labb3;

import se.liu.mohal172.labb1.Person;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


//ListManipulator is an abstract class that provides common operations for manipulating a list of Person objects.
public abstract class ListManipulator
{


    protected final List<Person> elements = new ArrayList<>();



    //Checks if the list is empty.
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    // Returns the size of the list.
    public int size() {
        return elements.size();
    }

    //Checks if the list contains the specified object.
    public boolean contains(final Object obj) {
        return elements.contains(obj);
    }

    //Clears the list, removing all elements.
    public void clear() {
        elements.clear();
    }

    // Returns an iterator over the elements in the list.
    public Iterator<Person> iterator() {
        return elements.iterator();
    }

    //Adds a Person object to the list.
    public void add( final Person person) {
        elements.add( person);
    }

    //Removes the Person object at the specified index from the list.
    public Person remove(final int i) {
        return elements.remove(i);
    }
}
