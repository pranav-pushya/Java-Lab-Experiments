import java.io.*;
import java.util.ArrayList;
public class Lab20_GenericsAndFiles {
    static class Box<T> {
        T value;
        void store(T v) { value=v; }
        T get() { return value; }
    }
    static class Student {
        int id,marks; String name;
        Student(int i,String n,int m) { id=i; name=n; marks=m; }
        public String toString() { return id+","+name+","+marks; }
    }
    public static void main(String[] args) throws IOException {
        Box<String> a=new Box<>(); Box<Integer> b=new Box<>(); Box<Student> c=new Box<>();
        a.store("Java"); b.store(42); c.store(new Student(11,"Arjun",76));
        System.out.println(a.get()); System.out.println(b.get()); System.out.println(c.get());
        File input=File.createTempFile("marks-input-", ".csv");
        File output=File.createTempFile("marks-updated-", ".csv");
        try(BufferedWriter w=new BufferedWriter(new FileWriter(input))) {
            w.write("11,Arjun,76\n12,Simran,91\n13,Karan,invalid\n");
        }
        ArrayList<Student> list=new ArrayList<>();
        try(BufferedReader r=new BufferedReader(new FileReader(input))) {
            String line;
            while((line=r.readLine())!=null) {
                String[] p=line.split(",");
                try {
                    if(p.length!=3) throw new IllegalArgumentException();
                    int id=Integer.parseInt(p[0]), marks=Integer.parseInt(p[2]);
                    if(id<=0 || p[1].isBlank() || marks<0 || marks>100) throw new IllegalArgumentException();
                    list.add(new Student(id,p[1],marks));
                } catch(IllegalArgumentException e) { System.out.println("Invalid: "+line); }
            }
        }
        for(Student s:list) if(s.id==11) { System.out.println("Found "+s); s.marks=82; }
        try(BufferedWriter w=new BufferedWriter(new FileWriter(output))) {
            for(Student s:list) { w.write(s.toString()); w.newLine(); }
        }
        System.out.println("Saved "+output);
    }
}
