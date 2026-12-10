
import java.util.Arrays;

class Student  implements Comparable<Student>{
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
   
    public int getAge() {
        return age;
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

    // public int compareTo(Student s1){
    //     return this.name.compareTo(s1.name);

    // }


    // public int compareTo(Student s1){
    //     return Integer.compare(this.age, s1.age);

    // }


    public int compareTo(Student s1){
        // return Double.compare(this.marks,s1.marks); ///--- Ascending order
        return Double.compare(s1.marks, this.marks); // Descending order

    }

    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", gender=" + gender + ", marks=" + marks + "]";
    }
}
class Mainclass1{
    public static void main(String[] args) {
        Student[] arr = {new Student("krishna",24,'M',68),new Student("karna",23,'M',74),new Student("Ankita",34,'F',54)};
        Arrays.sort(arr);
        for(int i = 0 ; i< arr.length;i++) {
            System.out.println(arr[i]);
    }
}
}

/*  comparator interface is functional interface which can only perform for collection of object but comparable is a normal interface which can perform both for non primitive type
 and collection of object so for this reason:-
 -- comparator can use compare()
 -- comparable can use compare to ()
 -- comparable also has only one abstract method but it is not a functional interface beacause it can perdorm for both non primitive and collection of object
 --but for non primitive we cannot use compare()
 --compare() can onlt be used for collection of object
 */