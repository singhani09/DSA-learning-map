import java.util.LinkedHashMap;
import java.util.Map;

class Max{
static int max;
static int result;
    public static void main(String[] args) {
        int [] arr = {1,2,2,3,3,3,4,4,5,5,6};
        Map < Integer,Integer> map = new LinkedHashMap<Integer,Integer>();
        for(int num : arr){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
            
            
            map.forEach((key,value)->  {
                if(value>max){
                    max = value;
                    result = key;
                }
            });
            System.out.println("max -->"+max);
    
            
            
        
    }
}