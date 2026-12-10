
import java.util.Arrays;
import java.util.List;

class Demo1{
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,20,30,40,10);

    //   list.stream()
    //   .map(n -> n * 10)
    // .filter(n -> n > 10)

    // .sorted()

    // .sorted(Comparator.reverseOrder())

    // .distinct()


    // .limit(2)

    // .skip(2)

    //   .forEach(System.out::println);

    //   .forEach(number -> System.out.println(number));

    // .filter(n -> n > 20)
    // .toList();
    // System.out.println(list);


//     .filter(n -> n > 20)
//     .count();

// System.out.println(list);


// int sum = list.stream()
//     .reduce(0, (a,b) -> a+b);

// System.out.println(sum);




boolean a = list.stream().anyMatch(n -> n > 30);
boolean b = list.stream().allMatch(n -> n > 5);
boolean c = list.stream().noneMatch(n -> n < 0);

System.out.println(c);
System.out.println(b);
System.out.println(a);



    }
}
