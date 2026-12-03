

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


class GroupAnagram{
    public static void main(String[] args) {
        String [] s1 = { "eat","tea","tan","ate","nat","bat"};

        Map<String,ArrayList<String>> map = new HashMap<String,ArrayList<String>>();

        for(String str : s1){
            char[] ch = str.toCharArray(); // converting from to string character Array

            Arrays.sort(ch); // sorting the array

            String str1 = new String(ch);  // converting the the character back to the string

            map.putIfAbsent(str1, new  ArrayList<String>()); // place the default key if it is absent or skip it (it create a map consisting of the key and empty values)

            map.get(str1).add(str); // if stores the value in the str to the specific key

        }

        List<ArrayList<String>> result = new ArrayList<ArrayList<String>>(map.values());
        System.out.println(result);



        }

    }

