package self;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.Employee;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) throws IOException {
        /*Stream<String> stream = Stream.of("Toyota","Tesla","Range Rover","Kia","Hyundai",
                "Byd","Lee","Mercedes-Benz","BMW","Sonata","Ferrari");
        stream.sorted(Comparator.comparing(e -> e.length())).toList()
                .forEach(System.out::println);*/

        String dataJSON = Files.readString(Path.of("data.json"));
        Gson gson = new Gson();
        Type type = new TypeToken<List<Employee>>(){}.getType();
        List<Employee> list = gson.fromJson(dataJSON,type);

       /* Map<String, Long> collect = list.stream()
                .collect(Collectors.groupingBy(Employee::getCountry,
                        TreeMap :: new,
                        Collectors.counting()));
        collect.forEach((k,v) -> System.out.println(k + "::" + v));*/

        int sum = list.stream().mapToInt(Employee::getAge).sum();
        //System.out.println(sum);
        Double collect = list.stream().collect(Collectors.averagingInt(Employee::getAge));
        //System.out.println(collect);


        IntSummaryStatistics summaryStatistics = list.stream().collect(Collectors.summarizingInt(Employee::getAge));
        System.out.println(summaryStatistics.getAverage());
        System.out.println(summaryStatistics.getMax());
        System.out.println(summaryStatistics.getMin());
        System.out.println(summaryStatistics.getSum());

        /*Map<String, Integer> integerMap = Stream.of("Java", "Scala", "Go", ".net",
                        "Python", "Groovy", "Rust", "Ruby", "C++","Java")
                .collect(Collectors.toMap(String::trim, String::length,
                        (k1,k2)
                        -> k1));
        BiConsumer<String, Integer> stringIntegerBiConsumer = (k, v) -> System.out.println(k + "::" + v);
                integerMap.forEach(stringIntegerBiConsumer);*/

    }
}
