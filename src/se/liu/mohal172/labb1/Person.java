package se.liu.mohal172.labb1;

import java.time.LocalDate;
import java.time.Period;

public class Person
{
    public static void main(String[] args) {
        final LocalDate birthDay = LocalDate.of(2000, 4, 1);
        final String name = "Mohannad" ;

        final LocalDate birthDay2 = LocalDate.of(1998, 2, 17);
        final String name2 = "Alaya" ;

        Person me = new Person(name,birthDay);
        System.out.println(me.getAge());
        System.out.println(me);

        Person him = new Person(name2,birthDay2);
        System.out.println(him);

    }

    private String name ;
    private LocalDate birthDay;

    public Person( String name, LocalDate birthDay) {
        this.name = name;
        this.birthDay = birthDay;
    }
     public int getAge(){
        LocalDate slut = LocalDate.now();
        int age = Period.between(birthDay, slut).getYears();
        return age;
    }

    @Override public String toString() {
        return "Person{" + "name='" + name + '\'' + ", age=" + new Person(name,birthDay).getAge() + '}';
    }
}
