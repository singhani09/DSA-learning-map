
import java.util.HashMap;

class Duplicate{
    public static void main(String[] args) {
        String str  = "indian are intelligent indian people are are intelligent ";
        HashMap<String,Integer> map = new HashMap<>();
        for(String alpha:str.trim().split(" ")){
            map.put(alpha,map.getOrDefault(alpha,0)+1);
        }
        map.forEach((key,value)-> {
            if(value>1){
        
            
        System.out.println(key);
            }
        }
            
            
    );
}
}


