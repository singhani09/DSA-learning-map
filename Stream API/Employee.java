import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Employee {


    private int id;
    private String name;
    private double salary;
    private String designation;
    private int experience;
    private String location;
    private String gender;

    public Employee(int id, String name, double salary, String designation,
                    int experience, String location, String gender) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.designation = designation;
        this.experience = experience;
        this.location = location;
        this.gender = gender;
    }

    public int getID() {
        return id;
    }

    public String getNAME() {
        return name;
    }

    public double getSALARY() {
        return salary;
    }

    public String getDESIGNATION() {
        return designation;
    }

    public int getEXPERIENCE() {
        return experience;
    }

    public String getLOCATION() {
        return location;
    }

    public String getGENDER() {
        return gender;
    }

    // ---------- Stream API practice ----------
    static List<Employee> l1 = new ArrayList<Employee>();

    public static void main(String[] args) {
        l1.add(new Employee(101, "Asha", 85000, "Java Full Stack Developer", 5, "Hyderabad", "Female"));
        l1.add(new Employee(102, "Rahul", 92000, "Backend Developer", 7, "Bengaluru", "Male"));
        l1.add(new Employee(103, "Sneha", 98000, "Java Full Stack Developer", 6, "Hyderabad", "Female"));
        l1.add(new Employee(104, "Kiran", 76000, "Java Full Stack Developer", 4, "Hyderabad", "Male"));
        l1.add(new Employee(105, "Divya", 88000, "QA Engineer", 8, "Chennai", "Female"));
        l1.add(new Employee(106, "Arjun", 105000, "Technical Lead", 10, "Pune", "Male"));
        l1.add(new Employee(107, "Priya", 91000, "Java Full Stack Developer", 9, "Hyderabad", "Female"));

        // l1.forEach(emp -> display(emp)); // print all emp data
        // Working in Hyderabad location
        // hydLocation();
        // getMaxSalary();
        // lessSalary();
        // femaleMaxExp();
        // maleMaxExp();
        both();
    }

    public static void both() {
    List<Employee> result = l1.stream()
            .filter(emp -> emp.getLOCATION().equalsIgnoreCase("Hyderabad"))

            .filter(emp -> emp.getDESIGNATION().equalsIgnoreCase("Java Full Stack Developer"))
            .collect(Collectors.toList());
            .count();

    result.forEach(emp -> display(emp));
}

    public static void hydLocation() {
        List<Employee> result = l1.stream()
                .filter(emp -> emp.getLOCATION().equalsIgnoreCase("Hyderabad"))
                .collect(Collectors.toList());


        result.forEach(emp -> display(emp));
    }

    public static void getMaxSalary() {
        Employee result = l1.stream()
                .max(Comparator.comparingDouble(Employee::getSALARY))
                .get();
        display(result);
    }

    public static void lessSalary() {
        List<Employee> result = l1.stream()
                .filter(emp -> emp.getSALARY() < 90000)
                .collect(Collectors.toList());

        result.forEach(emp -> display(emp));
    }

    public static void femaleMaxExp() {
        Employee result = l1.stream()
                .filter(emp -> emp.getGENDER().equalsIgnoreCase("Female"))
                .max(Comparator.comparingInt(Employee::getEXPERIENCE))
                .get();

        display(result);
    }

    public static void maleMaxExp() {
        Employee result = l1.stream()
                .filter(emp -> emp.getGENDER().equalsIgnoreCase("Male"))
                .max(Comparator.comparingInt(Employee::getEXPERIENCE))
                .get();

        display(result);
    }

    public static void display(Employee emp) {
        System.out.println("Id: " + emp.getID() + "  Name: " + emp.getNAME() + "  Salary: " + emp.getSALARY()
                + "  Designation: " + emp.getDESIGNATION() + "  Exp: " + emp.getEXPERIENCE() + "  Location: "
                + emp.getLOCATION() + "  Gender: " + emp.getGENDER());
    }
}
