package com.example.stream.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Stream_FlatMap {
	
	public static void main(String[] args) {
/*

	flatmap() - flatten + map
	used to convert nested streams into single stream.
	
	map() - we get nested structure
	flatmap() - we get flat structure
	
	flatmap()								map()
	
	one-to-many							one-to-one
	Returns single stream				Returns stream of stream
	flattens							no flattening
	size may change						size remains same
	complex/nested data					simple transformation
		
 */
		
		
//	1. List of list -> one list
		
		List<List<Integer>> nest = List.of(
				List.of(1,2),
				List.of(3,4)
				);
		nest.stream().flatMap( x -> x.stream()).forEach(System.out::println);
		
//		2. Flattens the string - words
		List<String> words = List.of("Java Spring", "React JS");		
		words.stream().flatMap( s -> Arrays.stream(s.split(" "))).forEach(System.out::println);
		
//		3. List of Arrays -> Stream
		
		List<String[]> list = List.of(
				new String[] {"A", "B"},
				new String[] {"C", "D"}
				);
		
		list.stream().flatMap( s -> Arrays.stream(s)).forEach(System.out::println);
				
		
//		4. Convert List<Optional<String>> into stream
		
		List<Optional<String>> opt = List.of(
				Optional.of("Java"),
				Optional.of(""),
				Optional.of("Spring")
				);
		opt.stream().flatMap(Optional::stream).forEach(System.out::println);
	
		
//		5. Split the character into single words
		System.out.println("Split the character into single words");
		List<String> charword = List.of("java", "Python", "Springboot");
		charword.stream().
				flatMap( w-> w.chars().mapToObj(c -> (char)c)).forEach(System.out::println);
		
//		6. Nested Set into single stream
		Set<Set<String>> set = Set.of(
				Set.of("A","B","C"),
				Set.of("C","E","D")
									
				); 
		
		set.stream().flatMap(Set::stream).forEach(System.out::println); // op:CDEBAC
		System.out.println("Duplictes removed: "+
				set
				.stream()
				.flatMap(Set::stream)
				.distinct()
				.collect(Collectors.toList()));
	}

}
