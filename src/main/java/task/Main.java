package task;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.Employee;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {
        String readString = Files.readString(Path.of("data.json"));
        Gson gson = new Gson();
        Type type = new TypeToken<List<Employee>>() {
        }.getType();


        List<Employee> employeeList = gson.fromJson(readString, type);
        String tableRows = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getCountry))
                .map(e-> "<tr><td>" + e.getFull_name() + "</td><td>" +
                        e.getCountry() + "</td><td>" + e.getAge() + "</td><td>" +
                        e.getTitle()  + "</td><td>" + e.getPhone_number() + "</td><tr>")
                .collect(Collectors.joining());


        String finalHTML  = "<html><body><tableBorder='1'><tr><th>Name</th><th>Country</th>Salary</th></tr>" +
                tableRows + "</table></body></html>";

        Files.writeString(Path.of("data.html"), finalHTML);

        System.out.println("HTML fayl muvaffaqiyatli tayyorlandi!");
    }
}