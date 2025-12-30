package com.example.stream.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Stream_Creation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		 Stream Creation ways
		
//		1. Arrays.stream()
		System.out.println("Using Arrays.stream()");
		int[] arr = {1,2,3,4,5};
		Arrays.stream(arr).forEach(System.out::println);

//		2. Stream.of()
		System.out.println("Using Stream.of()");
		Stream.of("c","Java","Python").forEach(System.out::println);
		Stream.of("JavaScript","C++",".Net").forEach(x -> System.out.println(x));
		
//		3. From Collection
		System.out.println("From collections");
		List<Integer> list = List.of(10,20,30,40);
		list.stream().forEach(System.out::println);
		
//		4. using stream.generate() -- Infinite Stream( helps to work with Iteration(loops))

		//		Stream.generate(() -> "Hello").forEach(System.out::println);
/*
 * 		Note: using stream.generate() way, should have to set the limit otherwise, it will generate infinite times.
 */
		System.out.println("using stream.generate()");
		Stream.generate(() -> "Hello").limit(5).forEach(System.out::println);
		
		
//		5. using stream.iterate()
		System.out.println("using stream.iterate()");
		Stream.iterate(1, n -> n+2).limit(10).forEach(System.out::println);
	}

}
