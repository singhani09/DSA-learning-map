

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class Amazon1 {
	private String status;
	private double totalAmount;
	private String customeremails;
	public Amazon1(String status,double totalAmount,String customeremails) {
		this.status=status;
		this.totalAmount=totalAmount;
		this.customeremails=customeremails;
	}
	public String getStatus() {
		return status;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public String getCustomeremails() {
		return customeremails;
	}
	public String toString() {
		return "[Status="+status+", TotalAmount="+totalAmount+", Customeremails="+customeremails+"]";
	}


}
public class Amazon{
	static List<Amazon1> l1=new ArrayList<Amazon1>();
	public static void main(String[] args) {
		l1.add(new Amazon1("delivered",5000,"piouyft@gmail"));
		l1.add(new Amazon1("Pending",8000,"pavii@gmail.com"));
		l1.add(new Amazon1("cancelled",6000,"abii@gmail.com"));
		l1.add(new Amazon1("delivered",4000,"nithya@gmail.com"));
		l1.add(new Amazon1("delivered",6000,"hlooo@gmail.com"));
		l1.add(new Amazon1("delivered",7000,"ajkjkj@gmail.com"));

		unique();

	}
	public static void unique() {
		List<String> res=l1.stream().filter(a->a.getStatus().equalsIgnoreCase("delivered")).filter(e->e.getTotalAmount()>5000)
				.map(a->a.getCustomeremails().toLowerCase()).sorted().distinct().collect(Collectors.toList());
		res.forEach((a)->System.out.println (a));
	}
}
