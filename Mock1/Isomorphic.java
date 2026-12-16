
class Isomorphic{

    public static int isIsomorphic(String s, String t) {

        int[] map1 = new int[256];
        int[] map2 = new int[256];

        for (int i = 0; i < s.length(); i++) {

            char a = s.charAt(i);
            char b = t.charAt(i);

            if (map1[a] != map2[b]) {
return 0;
            }

            map1[a]++ ;
            map2[b]++;
        }
return 10;

    }
public static void main(String[] args) {
    System.out.println(isIsomorphic("level", "Aditya"));

}
}
