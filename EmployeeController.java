import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/api/v1/employees")
    public List<Employee> getEmployees() {
        return List.of(
                new Employee(1, "Nguyen Van A", 1000),
                new Employee(2, "Tran Van B", 2000),
                new Employee(3, "Le Van C", 3000)
        );
    }
}
