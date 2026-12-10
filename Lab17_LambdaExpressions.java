import java.util.*;
import java.util.function.*;
public class Lab17_LambdaExpressions {
    static class Employee {
        String name; int salary;
        Employee(String n,int s) { name=n; salary=s; }
        public String toString() { return name+" "+salary; }
    }
    public static void main(String[] args) {
        List<Employee> staff=new ArrayList<>();
        staff.add(new Employee("Karan",28000)); staff.add(new Employee("Simran",42000));
        Supplier<Employee> sample=() -> new Employee("Arjun",32000);
        staff.add(sample.get());
        staff.sort(new Comparator<Employee>() {
            public int compare(Employee a,Employee b) { return Integer.compare(a.salary,b.salary); }
        });
        System.out.println(staff);
        staff.sort((a,b) -> Integer.compare(b.salary,a.salary));
        System.out.println(staff);
        Predicate<Employee> high=e -> e.salary>=30000;
        Function<Employee,String> name=e -> e.name;
        Consumer<String> display=System.out::println;
        for(Employee e:staff) if(high.test(e)) display.accept(name.apply(e));
    }
}
