import java.util.*;
public class Lab01_StudentRecords {
    static class Student {
        int rollNo, marks;
        String name;
        Student(int r, String n, int m) { rollNo = r; name = n; marks = m; }
        public String toString() { return rollNo + " " + name + " " + marks; }
    }
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashSet<Integer> ids = new HashSet<>();
        HashMap<Integer,Student> map = new HashMap<>();
        Student[] data = {new Student(11,"Arjun",76), new Student(12,"Simran",91),
                new Student(13,"Karan",65), new Student(11,"Duplicate",40)};
        for (Student s : data) {
            if (ids.add(s.rollNo)) {
                list.add(s);
                map.put(s.rollNo,s);
            } else System.out.println("Duplicate ID");
        }
        System.out.println(list);
        System.out.println("Search: " + map.get(12));
        map.get(13).marks = 82;
        list.remove(map.remove(11));
        ids.remove(11);
        list.sort(new Comparator<Student>() {
            public int compare(Student a, Student b) { return Integer.compare(a.marks,b.marks); }
        });
        System.out.println("Updated and sorted: " + list);
    }
}
