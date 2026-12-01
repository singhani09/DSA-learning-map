
import java.util.LinkedHashMap;
import java.util.Map;

class Frequency{
    public static void main(String[] args) {
        String str  = "indian are intelligent indian people are are intelligent ";
        Map<String,Integer> map = new LinkedHashMap<>();
        for(String alpha:str.split(" ")){
            map.put(alpha,map.getOrDefault(alpha,0)+1);
        }
        map.forEach((key,value)-> System.out.println(key+" "+ value));
    }
}