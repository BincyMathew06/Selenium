package stringOperations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorExample1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		List<Person> people = new ArrayList<Person>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));

        // Sorting by age
        people.sort(Comparator.comparing(Person::getAge));

        System.out.println(people);
        
        //Lamda expression
        
        Comparator <Person> nameComparator=(s1,s2)->s1.getName().compareTo(s2.getName());
        Collections.sort(people ,nameComparator);
        
        System.out.println(people);
        
        //Another way
        
        Comparator <Person> nameComparator1=new Comparator<Person>() {
        	
        	@Override
        	
        	public int compare(Person o1,Person o2) {
        		
        		return o1.getName().compareTo(o2.getName());
        	}
        	
        };
        Collections.sort(people ,nameComparator);
        
        System.out.println(people);
	}

}
class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
    public String toString() {
        return name + " (" + age + ")";
    }
}