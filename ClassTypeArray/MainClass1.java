
import java.util.Arrays;
import java.util.Comparator;

class Employee{
    private String name;
    private int age;
    private String ID;
    private double salary;
    private String location;
	public Employee(String name, int age, String iD, double salary, String location) {
		super();
		this.name = name;
		this.age = age;
		ID = iD;
		this.salary = salary;
		this.location = location;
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
	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", ID=" + ID + ", salary=" + salary + ", location="
				+ location + "]";
	}
	public String getID() {
		return ID;
	}
	public void setID(String iD) {
		ID = iD;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
}
class MainClass1{

    public static void main(String[] args) {

    //  Comparator <Employee> com = (e1,e2) -> (e1.getName().compareTo(e2.getName())>0)? 1: -1;
    // Comparator<Employee> com = (s1,s2) -> (s1.getAge() > s2.getAge())? 1:-1;
    //  Comparator <Employee> com = (e1,e2) -> (e1.getID().compareTo(e2.getID())>0)? 1: -1;
    //  Comparator <Employee> com = (e1,e2) -> (e1.getSalary() > e2.getSalary())? 1: -1;
     Comparator <Employee> com = (e1,e2) -> (e1.getLocation().compareTo(e2.getLocation())>0)? 1: -1;

        Employee[] arr = {new Employee("Animesh", 23, "cog.432", 567398, "bangalore"),new Employee("Rahul", 43, "indi.43452", 65569.98, "chennai"),new Employee("Abhishek", 32, "Acce.5244", 42562, "gurgaon"),new Employee("Yash", 54, "wip.5342", 5463, "pune")};
        Arrays.sort(arr,com);

        for(int i = 0 ; i< arr.length;i++) {
            System.out.println(arr[i]);
        }
        
    }
    
}
