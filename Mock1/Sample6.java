public class Sample6 {

    public static void main(String[] args) {
        String s = "heeeavyMachine";
        char ch [] = s.toCharArray();

        int [] arr = new int[127];

        for(char alpha:ch){
            arr[alpha]++;
        }

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==1){
                System.out.println((char) i + " "+ arr[i]);
            }
            
        }
    }

}
