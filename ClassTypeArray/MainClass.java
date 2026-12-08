
import java.util.Arrays;
import java.util.Comparator;

 class Student {
    private String name;
    private int age;
    private char gender;
    private double marks;
    public Student(String name, int age, char gender, double marks) {
        
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.marks = marks;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public char getGender() {
        return gender;
    }
    public void setGender(char gender) {
        this.gender = gender;
    }
    public double getMarks() {
        return marks;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }
    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", gender=" + gender + ", marks=" + marks + "]";
    }
    
    }
    class MainClass{
        public static void main(String[] args) {


// Comparator <Student> com = (s1,s2) -> (s1.getName().compareTo(s2.getName())>0)? 1: -1;


Comparator<Student> com = (s1,s2) -> (s1.getMarks()> s2.getMarks())? 1:-1;





            Student [] arr = {new Student("krishna",24,'M',68),new Student("karna",23,'M',74),new Student("Ankita",34,'F',54)};


            Arrays.sort(arr,com);    
            //  or   Arrays.sort(arr,com.reversed());  // ---------for decreasing order
            
            for(int i = 0 ; i< arr.length;i++) {
                System.out.println(arr[i]);
            }
        }
        
    }
    
    
    