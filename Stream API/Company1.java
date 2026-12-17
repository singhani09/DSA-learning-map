

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;



class Company{
	private String name;
	private String department;
	private double salary;
	private int experience;
	public Company(String nane, String department, double salary, int experience) {

		this.name = nane;
		this.department = department;
		this.salary = salary;
		this.experience = experience;
	}
	public String getNane() {
		return name;
	}
	public String getDepartment() {
		return department;
	}
	public double getSalary() {
		return salary;
	}
	public int getExperience() {
		return experience;
	}
	public String toString() {
		return "[Name="+name+", Department="+department+"Salary="+salary+", Experienece= "+experience+"]";
	}


}

public class Company1 {
	static List<Company> l1=new ArrayList<Company>();
	public static void main(String[] args) {
		l1.add(new Company("pavi","manager",7590967,4));
		l1.add(new Company("nithya","senior manager",6556788,7));
		l1.add(new Company("aaradhana","manager",986756,5));
		l1.add(new Company("sri","senior manager",34456,7));

		employee();
	}
	public static void employee() {
		Map<String,Double> res=l1.stream().filter(c->c.getExperience()>2)
				 .collect(Collectors.groupingBy(c->c.getDepartment(), Collectors.averagingDouble(c->c.getSalary())));
		System.out.println(res);
	}

}
