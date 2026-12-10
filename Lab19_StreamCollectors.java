import java.util.*;
import java.util.stream.Collectors;
public class Lab19_StreamCollectors {
    static class Student {
        String name,dept; int marks;
        Student(String n,String d,int m) { name=n; dept=d; marks=m; }
        public String toString() { return name+" "+marks; }
    }
    public static void main(String[] args) {
        List<Student> list=Arrays.asList(new Student("Arjun","CSE",76),new Student("Simran","CSE",91),new Student("Karan","ECE",32));
        System.out.println(list.stream().map(s -> s.name).collect(Collectors.toList()));
        System.out.println(list.stream().map(s -> s.dept).collect(Collectors.toSet()));
        System.out.println(list.stream().map(s -> s.name).collect(Collectors.joining(", ")));
        System.out.println(list.stream().collect(Collectors.groupingBy(s -> s.dept)));
        System.out.println(list.stream().collect(Collectors.partitioningBy(s -> s.marks>=40)));
        System.out.println("Count "+list.stream().collect(Collectors.counting()));
        DoubleSummaryStatistics stats=list.stream().collect(Collectors.summarizingDouble(s -> s.marks));
        System.out.println("Average "+stats.getAverage()+" Min "+stats.getMin()+" Max "+stats.getMax());
    }
}
