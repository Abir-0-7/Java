import java.util.*;

class Student {
    private String name;
    private int age;
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
}
class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList < Student > students = new ArrayList < > ();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int age = sc.nextInt();
            students.add(new Student(name, age));
        } 
        
        // Complete the collection traversal and generate the required report. 
        
        // TODO:
        // Print the number of minor students in the format:
        // Minor Count: <count>
        int minorcount=0;
        Student oldstudent=null;
        System.out.println("Eligible Students:");
        for (Student x:students){
            if(x.getAge()>=18){
                System.out.println(x.getName());
            }
            else{
                minorcount++;
            }
            if(oldstudent==null || x.getAge()>oldstudent.getAge()){
                oldstudent=x;
            }
        }
        System.out.println(
                "Minor Count: " + minorcount
        );
        
        // TODO:
        // Print the oldest student's name and age in the format:
        // Oldest Student: <name> <age>
        
        System.out.println(
                "Oldest Student: " +
                oldstudent.getName()+
                " " +
                oldstudent.getAge()
        );
        sc.close();
    }

}