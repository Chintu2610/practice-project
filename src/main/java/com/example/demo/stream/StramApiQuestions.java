package com.example.demo.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StramApiQuestions {
	public static void main(String[] args) {
		String str="aabcc";
//		StringBuilder stb=new StringBuilder();
//		Arrays.stream(str.split("")).distinct().forEach(s-> stb.append(s));
//		System.out.println(stb);
		//str.chars().distinct().mapToObj(c->(char)c).forEach(System.out::print);
		//findOccurence();
		//findMultiplyOfFirstTwoNum();
		printReverseOfAString();
	}
	public static void secondLargestWord()
	{
		String str="my name is chintu";
		Optional<String> ans= Arrays.stream(str.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst();
		System.out.println( ans.get());
	}
	public static void secondLargestWordLength()
	{
		String str="my name is chintu";
		int ans= Arrays.stream(str.split(" ")).map(x->x.length()).sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.print(ans);
		}
	//find occurence of each word
	public static void findOccurence()
	{
		String str="my my name name name is chintu";
		Map<String,Long> ans= Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(ans);
	}
	//find words containing 2 vowels
	public static void findExactNoOfVowels()
	{
		String str="my my name name name is chintu";
		Arrays.stream(str.split(" ")).filter(x->x.replaceAll("[^aeiouAEIOU]", "").length()==2).forEach(System.out::println);
	}
	public static void filterOddAndEvenNoFromStream()
	{
		List<Integer> temp=Arrays.asList(1,2,3,4,5,6,7,8);
		 temp.stream().collect(Collectors.groupingBy(x->x%2==0,Collectors.toList())).entrySet().forEach(System.out::println);;
		
	}
	public static void findOccurenceOfEachCharacter()
	{
		String str="my my name name name is chintu";
		//Map<Character, Long> ans= str.chars().mapToObj(x->(char)x).collect(Collectors.groupingBy( x->x, Collectors.counting()));
		//System.out.println(ans);
		Arrays.stream(str.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().forEach(System.out::println);;
	}
	public static void findTheSumOfUniqueElements()
	{
		//find words containing 2 vowels
//		List<Integer> temp=Arrays.asList(1,2,2,3,3,4);
//		int res= temp.stream().distinct().mapToInt(Integer::intValue).sum();
		long[] arr= {1,2,3,4,4};
		long ans= Arrays.stream(arr).distinct().sum();
		System.out.println(ans);
	}
	public static void findFirstNonRepeatingCharacter()
	{
		String str=" hellohworld.";
		String ch= Arrays.stream(str.split("")).filter(c->!c.equals(" ")).filter(c->str.indexOf(c)==str.lastIndexOf(c)).findFirst().get();
		System.out.println(ch);
	}
	public static void findFirstRepeatingCharacter()
	{
		String str=" ellohworld.";
		String ch= Arrays.stream(str.split("")).filter(c->!c.equals(" ")).filter(c->str.indexOf(c)!=str.lastIndexOf(c)).findFirst().get();
		System.out.println(ch);
	}
	//group numberes like 10-20, 20-30 ...
	public static void findRangeOfNumber()
	{
		Integer[] arr= {10,12,28,25,45,46,34,35};
		List<Integer> arr1=Arrays.stream(arr).collect(Collectors.toList());
		Map<Integer,List<Integer>> ans= arr1.stream().collect(Collectors.groupingBy((x->x/10*10),LinkedHashMap::new, Collectors.toList()));
		System.out.println(ans);
	}
	public static void findIntegerValues()
	{
		String[] str= {"chintu","123","3453","sf","3"};
		List<Integer> ans= Arrays.stream(str).filter(x->x.matches("[0-9]+")).map(Integer::valueOf).collect(Collectors.toList());
		System.out.println(ans);
	}
	public static void findMultiplyOfFirstTwoNum()
	{
		Integer[] arr= {10,12,28,25,45,46,34,35};
		Integer ans= Arrays.stream(arr).limit(2).reduce(1,(a,b)->a*b);
		System.out.println(ans);
	}
	public static void groupTheAnagrams()
	{
		String[] s= {"pat","nap","tap","Pan"};
		Collection<List<String>> ans= Arrays.stream(s).collect(
				Collectors.groupingBy(x->Arrays.stream(x.toLowerCase().split("")).sorted().collect(Collectors.toList()))
				).values();
		System.out.println(ans);
	}
	public static void findMultipleOfAlternativeNumbers()
	{
		int[] arr= {1,2,3,4,5,6};
		int ans= IntStream.range(0, arr.length).filter(x->x%2==0).map(x->arr[x]).reduce(1,(x,y)->x*y);
		System.out.println(ans);
	}
	public static void MultipleOfFirstLastSecondETC()
	{
		int[] arr= {1,2,3,4,5,6};
		IntStream.range(0, arr.length/2).map(x->arr[x]*arr[arr.length-x-1]).forEach(System.out::println);
	}
	public static void moveAllZerosToFirst() {
		int[] arr= {0,0,0,4,5,6};
		List<Integer> zeros=Arrays.stream(arr).boxed().filter(x->x==0).collect(Collectors.toList());
		List<Integer> nonZeros=Arrays.stream(arr).boxed().filter(x->x!=0).collect(Collectors.toList());
		List<Integer> ans=new ArrayList<>();
		ans.addAll( zeros);
		ans.addAll(nonZeros);
		ans.forEach(System.out::println);
	}
	public static void moveAllZerosToFirst1() {
		int[] arr= {0,0,0,4,5,6};
		 List<Integer> ans= Arrays.stream(arr).boxed().collect(Collectors.partitioningBy(x->x!=0)).values().stream().flatMap(x->x.stream()).collect(Collectors.toList());
		System.out.println(ans);
	}
	public static boolean ifDistinctReturnTrue() {
		int[] arr= {1,2,3,4,5,6,6};
		return arr.length == Arrays.stream(arr).boxed().distinct().count();
	
	}
	public static void ifDistinctReturnTrue1() {
		int[] arr= {1,2,3,4,5,6};
		Map<Integer, Long> ans= Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(ans.values().stream().noneMatch(x->x>1));
	}
	public static void groupByMiddleChar() {
		String[] str= {"abc","abc","def","def"};
		Map<Character,List<String>> ans= Arrays.stream(str).collect(Collectors.groupingBy(s->s.charAt(1),Collectors.toList()));
		System.out.println(ans);
	}
	public static void sumOfArray() {
		List<Integer> arr=Arrays.asList(1,2,3,4);
		arr.stream().mapToInt(Integer::intValue).sum();
	}
	public static void sortInAlphabeticalOrder() {
		String[] str= {"abc","abc","def","def","bd"};
		Arrays.stream(str).sorted().forEach(System.out::println);
	}
	public static void distinctOddNumber() {
		List<Integer> arr=Arrays.asList(1,2,3,4,5,6,7,8,2,3);
		arr.stream().distinct().filter(x->x%2!=0).forEach(System.out::println);
	}
	public static void unionOfTwoList() {
		List<Integer> list1= Arrays.asList(1,2,3,4,5,6,7,8,2,3);
		List<Integer> list2=Arrays.asList(11,12,13);
		List<Integer> ans= Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList());
		ans.forEach(System.out::println);
	}
	public static void unionOfTwoList1() {
		List<Integer> list1=new ArrayList<>( Arrays.asList(1,2,3,4,5,6,7,8,2,3));
		List<Integer> list2=Arrays.asList(11,12,13);
		list1.addAll(list2);
		list1.forEach(System.out::println);
	}
	public static void kthSmallestNumber() {
		List<Integer> list1=new ArrayList<>( Arrays.asList(1,2,3,4,5,6,7,8,2,3));
		int k=3;
		int ans= list1.stream().distinct().sorted().skip(k-1).findFirst().get();
		System.out.println(ans);
	}
	public static void removeCharFromString() {
		List<String> str= Arrays.asList("121c","sdf13");
		Pattern pattern=Pattern.compile("[^0-9]");
		List<String> ans=str.stream().map(x->pattern.matcher(x).replaceAll("")).collect(Collectors.toList());
		System.out.println(ans);
	}
	public static void printNumFromArray() {
		List<String> str= Arrays.asList("12","121c","sdf13");
		Pattern pt=Pattern.compile("[0-9]");
		List<String> ans= str.stream().filter(x->x.matches("[0-9]+")).collect(Collectors.toList());
		System.out.println(ans);
	}
	public static void convertToUpperCase() {
		List<String> str= Arrays.asList("chintu","fds1","ds");
		List<String> ans= str.stream().map(x->x.toUpperCase()).collect(Collectors.toList());
		System.out.println(ans);
	}
	public static void calculateAverage() {
		List<Integer> list=new ArrayList<>( Arrays.asList(1,2,3));
		Double avg= list.stream().mapToInt(Integer::intValue).average().getAsDouble();
		System.out.println("avg="+avg);
		int sum= list.stream().reduce(0,(x,y)->x+y).intValue();
		System.out.println(sum);
	}
	public static void intersectionOfTwoList()
	{
		List<Integer> list1=Arrays.asList(1,2,3,4) ;
		List<Integer> list2=Arrays.asList(3,4,5,6);
		list1.stream().filter(list2::contains).collect(Collectors.toList()).forEach(System.out::println);
		//System.out.println(ans);
	}
	public static void findCountOFDomail() {
		List<String> str=Arrays.asList("chintu@gmail.com","pintu@gmail.com","chintu@yahoo.com");
		Map<String, Long> ans= str.stream().map(x->x.substring(x.indexOf("@"))).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(ans);
	}
	public static void convertObjectToString() {
		List<Employee> emp=Arrays.asList(new Employee("chintu",1,"hyd"),new Employee("pintu",2,"puri"));
		String ans= emp.stream().map(x->x.getName()).collect(Collectors.joining(" | "));
		System.out.println(ans);
	}
	public static void groupStringByFirstCharacter() {
		List<String> str= Arrays.asList("alpha","beta","ajit");
		Map<Character, Long> ans= str.stream().collect(Collectors.groupingBy(x->x.charAt(0),Collectors.counting()));
		System.out.println(ans);
	}
	public static void groupEmployeeByCity() {
		List<Employee> employees=Arrays.asList(new Employee("chintu",1,"hyd"),new Employee("pintu",2,"hyd"),new Employee("ajit",3,"puri"));
		employees.stream().collect(Collectors.groupingBy(Employee::getCity,Collectors.toList())).forEach((k,v)->System.out.println(k+" "+v));;
		
	}
	public static void multiplyArrayOfElements() {
		Integer[] arr= {1,2,3,4,5};
		int ans= Arrays.stream(arr).reduce(1,(x,y)->x*y);
		System.out.println(ans);
	}
	public static void streamTOString() {
		List<String> str= Arrays.asList("alpha","beta","ajit");
		String ans= str.stream().map(x->x.toUpperCase()).collect(Collectors.joining(" "));
		System.out.println(ans);
	}
	public static void filterEmployees() {
		List<Employee> employees=Arrays.asList(new Employee("chintu",1,"hyd"),new Employee("pintu",2,"hyd"),new Employee("ajit",3,"puri"),new Employee("ajit",3,"puri"));
		List<String> ans= employees.stream().map(Employee::getName).distinct().sorted().toList();
		ans.forEach(System.out::println);
	} 
	public static void removeDuplicateFromString() {
		String str="aabb";
		String ans= Arrays.stream(str.split("")).distinct().collect(Collectors.joining(""));
		
	}
	public static void averageOfMaleAndFemaleEmployee() {
		List<Employee> emp=Arrays.asList(new Employee("chintu",1,"hyd","M"),new Employee("pintu",23,"hyd","M"),new Employee("jyoti",12,"hyd","F"),new Employee("bhanu",23,"hyd","F"));
		Map<String, Double> ans= emp.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingLong(Employee::getAge)));
		System.out.println(ans);
	}
	public static void useOfToArray() {
		List<Integer> list=Arrays.asList(1,2,3,4) ;
		Integer[]  arr=list.stream().toArray(Integer[]::new);
		Arrays.stream(arr).forEach(System.out::println);
	}
	public static void useOfGenerate()
	{
		Stream.generate(Math::random).map(x->{
			return Math.floor(x*10);
			
		}).limit(5).forEach(System.out::println);
	}
	public static void useOfIterate()
	{
		Stream.iterate(0, n->n+2).limit(5).forEach(System.out::println);
	}
	public static void useOfOf() {
		Stream<String> stream1= Stream.of("hi chintu");
		Stream<String> stream2=Stream.of("hi pintu");
		Stream.concat(stream1, stream2).forEach(System.out::println);;
	}
	public static void printMiddleCharacterOfString() {
		String str="chintu";
		int l=str.length();
		int mid=l/2;
		Object ans= IntStream.range(0, l).filter(x->(l%2==0)?(x==mid || x==mid-1):x==mid).mapToObj(str::charAt).collect(StringBuilder::new,StringBuilder::append,StringBuilder::append);
		System.out.println(ans);
	}
	public static void sortNumbersStartingwithOne() {
		int[] arr= {1,22,122,134};
		List<Integer> ans= Arrays.stream(arr).distinct().mapToObj(String::valueOf).filter(x->x.charAt(0)=='1').mapToInt(Integer::valueOf).boxed().sorted(Collections.reverseOrder()).collect(Collectors.toList());
		System.out.println(ans);
	}
	public static void filterAndModifyEmployeeData() {
		List<Employee> emps= Arrays.asList(new Employee("chintu",2,"hyd","M",10000),new Employee("pintu",21,"hyd","F",12000),new Employee("rama",22,"hyd","M",14000));
		List<Employee> ans= emps.stream().filter(x->x.getSalary()>10000).map(
				x->{
					x.setSalary(x.getSalary()+1000);
					return x;
				}
				).collect(Collectors.toList());
		ans.forEach(System.out::println);
	}
	public static void filterEmployeesBasedOnFirstThenLastName() {
		List<Employee> emps= Arrays.asList(new Employee("chintu",2,"hyd","M",10000),new Employee("chintu",21,"ahmedabad","F",12000),new Employee("rama",22,"hyd","M",14000));
		emps.stream().sorted(Comparator.comparing(Employee::getName).reversed().thenComparing(Employee::getCity)).collect(Collectors.toList()).forEach(System.out::println);;
	}
	public static void findCountOfSubstringInAStream() {
		String str="byebyeibye";
		String check="bye";
		long ans= IntStream.range(0, str.length()-2).filter( x->str.substring(x,x+check.length()).equals(check)).count();
		System.out.println(ans);
	}
	public static void findDepartmentWithMaximumStudent() {
		List<Student> std=Arrays.asList(new Student("chintu","IT"),new Student("pintu","IT"),new Student("durga","QA"));
		Entry<String,Long> ans= std.stream().collect(Collectors.groupingBy(Student::getDepartment,TreeMap::new,Collectors.counting()))
		 .entrySet().stream().max(Map.Entry.comparingByValue()).get();
		 System.out.println(ans);
	}
	public static void findAverageSalaryOfEachDepartment() {
		List<Employee> emp=Arrays.asList(new Employee("chintu",1000,"IT"),new Employee("pintu",1000,"IT"),new Employee("jyoti",500,"testing"));
		Map<String,Double> ans= emp.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingLong(Employee::getSalary)));
		System.out.println(ans);
	}
	public static void returnCharacterWithMaxFreq()
	{
		String str="aaaabbbbbbb";
		Entry<String,Long> ans= Arrays.stream(str.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().reduce((x,y)->{
			return x.getValue()>y.getValue()? x:y;
			}).get();
		System.out.println(ans);
	}
	public static void convertListOfStringToMapOfStringAndItsLength()
	{
		List<String> str=List.of("chintu","raj","byamakesh");
		Map<Object, Object> ans= str.stream().collect(Collectors.toMap(x->x, y->y.length()));
		System.out.println(ans);
	}
	public static void printReverseOfAString()
	{
		String str="chintu";
		StringBuilder sbr=new StringBuilder(str);
		String ans=sbr.reverse().toString();
		System.out.println(ans);
	}
}
