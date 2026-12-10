
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Practice{
    public static void main(String[] args) {
        List<Integer> l = new ArrayList(Arrays.asList(43,73,23,45,23));

        for(int i = 0 ;  i < l.size() ; i++){
            for(int j = 0;j < l.size()-1-i; j++){

                if(l.get(j)%10 > l.get(j+1)%10){

                    int t = l.get(j);

                    l.set(j, l.get(j+1));

                    l.set(j+1, t);
        }
    }
}
l.forEach((no)-> System.out.println(no));
}
}