package org.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) throws IOException {

        /*Stream<String> apple = Stream.of("Apple", "Samsung", "Xiaomi", "Lg", "Redmi","Poco","Appl");
        Function<String, Integer> keyExtractor = e -> e.length();
        apple.sorted(Comparator.comparing(keyExtractor,Comparator.reverseOrder()))
                .forEach(System.out::println);


        Stream<Integer> integerStream = Stream.of(10, 123, 34, 5, 553, 231, 32, 4, 679, 6, 6, 67);
        integerStream.sorted().forEach(System.out::println);*/

        String dataJSON = Files.readString(Path.of("data.json"));

        Gson gson = new Gson();
        Type type = new TypeToken<List<Employee>>() {
        }.getType();

        List<Employee> employeeList = gson.fromJson(dataJSON, type);
        employeeList.stream().sorted(Comparator.comparing(
                                Employee::getFull_name)
                        .thenComparing(Employee::getUser_name)
                        .thenComparing(Employee::getAge)
                        .thenComparing(Employee::getTitle)
                        .thenComparing(Employee::getCountry)
                        .thenComparing(Employee::getPhone_number))
                .forEach(System.out::println);
    }
}