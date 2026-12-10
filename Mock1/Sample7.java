// public class Sample7 {
// public static void main(String[] args) {
//     String s1 = "cat";
//     String s2 = "act";

//     int [] arr = new int[127];

//     for(char c1 : s1.toCharArray()){
//         arr[c1]++;
//     }
//     for(char c2 : s2.toCharArray()){
//         arr[c2]--;
//     }

//     for (int i = 0; i < arr.length; i++) {
//         if(arr[i]!=0){
//             System.out.println("Not a anagram");
//             return;
//         }
//      }
//     System.out.println("anagram");
//    }
// }


import java.util.HashSet;

class Sample7 {

 public  static boolean containsDuplicate(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for(int num : nums) {

            if(set.contains(num)) {
                return true;
            }

            set.add(num);
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int []{12,14,15}));
    }
}


