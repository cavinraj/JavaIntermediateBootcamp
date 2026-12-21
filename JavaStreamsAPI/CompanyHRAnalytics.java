package JavaStreamsAPI;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CompanyHRAnalytics {
    record Employee(String name, String department, int yearsExperience, double salary) {}

    List<Employee> employees = List.of(
        new Employee("Alice", "Engineering", 5, 110000.0),
        new Employee("Bob", "Marketing", 2, 65000.0),
        new Employee("Charlie", "Engineering", 2, 85000.0),
        new Employee("Diana", "Design", 4, 90000.0),
        new Employee("Evan", "Marketing", 6, 85000.0),
        new Employee("Fiona", "Engineering", 7, 130000.0),
        new Employee("George", "Design", 1, 58000.0),
        new Employee("Hannah", "Engineering", 3, 110000.0)
    );

    void main() {
        
        List<String> seniorEngineerRoster = employees.stream()
                                                     .filter(e -> e.yearsExperience() >= 3 && e.department().equals("Engineering"))
                                                     .map(Employee::name)
                                                     .sorted()
                                                     .toList();

        IO.println(seniorEngineerRoster);

        double totalMarketingSalary = employees.stream()
                                               .filter(e -> e.department().equals("Marketing"))
                                               .mapToDouble(e -> e.salary() + 5000)
                                               .sum();
        
        IO.println(totalMarketingSalary);

        List<Double> highestSalaries = employees.stream()
                                                .map(Employee::salary)
                                                .sorted(Comparator.reverseOrder())
                                                .distinct()
                                                .limit(2)
                                                .toList();
        
        IO.println(highestSalaries);

        // Check whether every employee earns at least $50,000
        boolean payrollAudit = employees.stream()
                                        .allMatch(e -> e.salary() >= 50000);

        
        // Find the first employee in "Design" with less than 2 years of experience                                
        Employee firstDesignEmployee = employees.stream()
                                                .filter(e -> e.department().equals("Design") && e.yearsExperience() < 2)
                                                .findFirst()
                                                .orElse(new Employee("No Match","None", 0, 0.0));

        IO.println(payrollAudit);
        IO.println(firstDesignEmployee.name());

        // Group all employees by department into a Map<String, List<Employee>>, then print how many employees are in "Engineering".
        Map<String,List<Employee>> departmentHeadcount = employees.stream()
                                                                  .collect(Collectors.groupingBy(Employee::department));

        IO.print(departmentHeadcount.get("Engineering").size());

    }
}
