package se.liu.mohal172.labb3;

import se.liu.mohal172.labb1.Person;

import java.time.LocalDate;

 // TestProgram is a class that demonstrates the usage of Stack and Queue data structures.

public class TestProgram
{

    public static void main(String[] args) {
	// Skapa en Stack
	Stack stack = new Stack();

	// Lägg till 5 personer
	final LocalDate birthDay = LocalDate.of(2000, 4, 1);

	stack.push(new Person("David",birthDay));
	stack.push(new Person("Krille",birthDay));
	stack.push(new Person("Jan",birthDay));
	stack.push(new Person("Ahmad",birthDay));
	stack.push(new Person("Ali",birthDay));


	// Plocka ut och skriv ut elementen
	while (!stack.isEmpty()) {
	    System.out.println(stack.pop());
	}

	// Skapa en Queue
	Queue queue = new Queue();

	// Lägg till 5 personer
	queue.enqueue(new Person("Maya",birthDay));
	queue.enqueue(new Person("Merwa",birthDay));
	queue.enqueue(new Person("Alva",birthDay));
	queue.enqueue(new Person("Alma",birthDay));
	queue.enqueue(new Person("Eva",birthDay));

	// Plocka ut och skriv ut elementen
	while (!queue.isEmpty()) {
	    System.out.println(queue.dequeue());
	}
    }
}
