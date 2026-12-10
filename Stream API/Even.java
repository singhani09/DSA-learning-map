
import java.util.Arrays;
import java.util.List;

class Even{
    public static void main(String[] args) {
        // List<Integer> list = Arrays.asList(1,2,3,4,5,6,7);
        List<String> list = Arrays.asList("krishna","Arjuna","Radhe","Rukmani","bheeshma","Shakuni");



        list.stream()
        // .filter(n-> n%2==0)
        // .filter(n-> n%2==1)
        .filter(n-> n.length()>6)

        .forEach(System.out::println);
    }
}
