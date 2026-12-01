

class Anagram{
    public static void main(String[] args) {
  
   String s1 ="acting";
   String s2 ="according";
   int[] arr = new int[127];


        //traversal of String s1
    for(int i = 0;i<s1.length();i++){
        char ch = s1.charAt(i);
    arr[ch]++;
    }
        // traversal of String s2
        for(int i = 0;i<s2.length();i++){
            char ch = s2.charAt(i);
        arr[ch]--;
        }

        //traversal of Array

        for(int i = 0;i<arr.length;i++){
            if(arr[i]!=0){
                System.out.println("not a anagram");
                return;
            }
        }
        System.out.println("Anagram");
    }
}
        


// import java.util.Scanner;
// class Anagram{
//     public static void main(String[] args) {
  
//    Scanner sc = new Scanner(System.in);
//    int[] arr = new int[127];
//    System.out.println("String 1 -->");
//    String s1 = sc.nextLine();
//    System.out.println("String 2  -->");
//    String s2 = sc.nextLine();


//         //traversal of String s1
//     for(int i = 0;i<s1.length();i++){
//         char ch = s1.charAt(i);
//     arr[ch]++;
//     }
//         // traversal of String s2
//         for(int i = 0;i<s2.length();i++){
//             char ch = s2.charAt(i);
//         arr[ch]--;
//         }

//         //traversal of Array

//         for(int i = 0;i<arr.length;i++){
//             if(arr[i]!=0){
//                 System.out.println("not a anagram");
//                 return;
//             }
//         }
//         System.out.println("Anagram");
//     }
// }
    // import java.util.Scanner;    

    // class Anagram {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         System.out.println("Enter the first String");
    //         String s1 = sc.nextLine();
    //         System.out.println("Enter the Second String");
    //         String s2 = sc.nextLine();
    //         sc.close();
    
    //         // ignore spaces and letter case
    //         s1 = s1.replaceAll("\\s", "").toLowerCase();
    //         s2 = s2.replaceAll("\\s", "").toLowerCase();
    
    //         // different lengths can never be anagrams
    //         if (s1.length() != s2.length()) {
    //             System.out.println("Not an Anagram");
    //             return;
    //         }
    
    //         int[] arr = new int[65536]; // one slot for every possible char value
    
    //         for (char c : s1.toCharArray()) {
    //             arr[c]++;
    //         }
    //         for (char c : s2.toCharArray()) {
    //             arr[c]--;
    //         }
    
    //         for (int count : arr) {
    //             if (count != 0) {
    //                 System.out.println("Not an Anagram");
    //                 return;
    //             }
    //         }
    //         System.out.println("Anagram");
    //     }
    // }