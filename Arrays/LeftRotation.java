// import java.util.Arrays;
// class LeftRotation{
//     public static void main(String[] args) {
//         int[] arr = {1,2,3,4,5,6};
//         int k = 1;
//         k = k % arr.length;
        
//         for(int i = 0; i <k; i++){
//             int last = arr[0];
//             for(int j = 0 ; j<arr.length-1;j++){
//         arr[j] = arr[j+1];
//         }
//         arr[arr.length-1]=last;


//         System.out.println(Arrays.toString(arr));
       


//     }
    
    
    
// }
// }





import java.util.Arrays;
class LeftRotation{
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};

        int k = 3, n = arr.length;

        k = k % n;

        int temp[] = new int[n];

        for (int i = 0; i < n; i++) {
            temp[i] = arr[(i+k)% n];
            
        }
        System.out.println(Arrays.toString(temp));
    }
}