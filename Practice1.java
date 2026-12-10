
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Practice1{
    public static void main(String[] args) {
        Comparator<Integer> com = new Comparator<Integer>(){
            public int compare(Integer a,Integer b){
                return (a % 10 > b % 10) ? 1 : -1;


                
            }
        };

        List<Integer> l1 = new ArrayList<>(Arrays.asList(23,47,82,71,65,94));

        Collections.sort(l1,com);

        l1.forEach((no) -> System.out.println(no));

    }
}