import java.util.*;
public class Lab18_StreamOperations {
    public static void main(String[] args) {
        List<Integer> nums=Arrays.asList(9,2,6,2,8,4,1);
        System.out.println(nums.stream().filter(n -> n%2==0).distinct().sorted().skip(1).limit(2).map(n -> n*3).toList());
        System.out.println("Count "+nums.stream().count());
        System.out.println("Min "+nums.stream().min(Integer::compare).get());
        System.out.println("Max "+nums.stream().max(Integer::compare).get());
        System.out.println("First "+nums.stream().findFirst().get());
        System.out.println("Any above 7 "+nums.stream().anyMatch(n -> n>7));
        System.out.println("Stream sum "+nums.stream().reduce(0,(a,b) -> a+b));
        int total=0;
        for(int n:nums) total+=n;
        System.out.println("Loop sum "+total);
    }
}
