public class Sample5 {
public static void main(String[] args) {
    String str = " my my knows knows malyalam malyalam";

    String [] st = str.split(" ");

    for (int i = 0; i < st.length-1; i++) {
        if(!st[i].equals (st[i+1])){
            System.out.print(st[i]+" ");
        }
        
    }
    System.out.println(st[st.length-1]);
}
}
