import java.util.LinkedHashMap;
import java.util.Map;

public class Max{
    static int max;
    static char res;
    public static void main(String[] args) {
        char[] ch = {'a','a','a','b','b','b','c','c','c','d','e','e'};
        Map<Character,Integer> map = new LinkedHashMap<>();
        for(char alpha:ch){
            map.put(alpha,map.getOrDefault(alpha,0)+1);
        }
        map.forEach((key,value)-> {
            if(value>max){
                max = value;
                res = key;
            }
        });

        
         System.out.println(res);
    
}
}


