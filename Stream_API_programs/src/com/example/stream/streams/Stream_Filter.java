package com.example.stream.streams;

import java.util.ArrayList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class Stream_Filter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
/*		filter() always returns a Stream and never modifies original data
	 	✔ filter() is used to select elements based on condition
		✔ It takes a Predicate functional interface
		✔ Predicate returns boolean
		✔ filter() returns a new Stream
		✔ Original collection not modified
*/	
		
//		1. Filter even numbers
		List<Integer> list = List.of(1,2,3,4,5,6,7,8);
		
		list.stream().filter(n -> n%2 ==0).forEach(System.out::println);

//		2. Filter Odd numbers
		list.stream().filter(n->n%2!=0).forEach(System.out::println);
		
//		3. Numbers greater than 50
		
		List<Integer> list1 = List.of(14,88,90,50,43,49,75);
		List<Integer> greater = list1.stream().filter(x-> x > 50).collect(Collectors.toList());
		System.out.println(greater);
		
//		4. numbers less than 50
		List<Integer> smaller = list1.stream().filter(x -> x<50).collect(Collectors.toList());
		System.out.println(smaller);
		
//		5. Starts with 'A'
		List<String> names = List.of("Alice","Mani","Bob","Alex","Arun");
		List<String> a_names = names.stream().filter(n -> n.startsWith("A")).collect(Collectors.toList());
		System.out.println(a_names);
		
//		6. Ends with 'e'
		names.stream().filter(x -> x.endsWith("e")).forEach(System.out::println);
	
//		7. filter non-empty things
		List<String> data = List.of("Java","","String","Gokhul","Spring");
		data.stream().filter(s -> !s.isEmpty()).forEach(System.out::println);
		
//		8. filter string when length > 5
		System.out.println("length > 5");
		data.stream().filter( n -> n.length() > 5).forEach(System.out::println);
		
//		9. Filter positive & negative numbers
		System.out.println("Positive numbers");
		List<Integer> num = List.of(-1,-2,0,1,5);
		num.stream().filter(n -> n > 0).forEach(System.out::println);
		System.out.println("Find negative numbers");
		num.stream().filter(n-> n<0).forEach(System.out::println);
		
//		10. Find distinct elements using Filter(i.e, Removes Duplicates)
		System.out.println("Find unique elements");
		List<Integer> val = List.of(1,1,2,3,4,2,5,6,7,5);
		Set<Integer> set = new HashSet<Integer>();
		
		val.stream().filter( x -> set.add(x)).forEach(System.out::println);
		
//		11. Filter even numbers from Scanner input
		List<Integer> sc_list = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i=1;i<=n;i++) {
			System.out.println("Enter value to add: ");
			int value = sc.nextInt();
			sc.nextLine();
			
			sc_list.add(value);
		}
		sc.close();
		
		List<Integer> res = sc_list.stream().filter( a -> a %2 == 0).collect(Collectors.toList());
		System.out.println("Even numbers using Scanner input: "+res);
		
	}

}
