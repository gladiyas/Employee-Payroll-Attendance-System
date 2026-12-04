package service;
import model.Employee;
import repository.EmployeeRepository;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;
public class PayrollService {
    private final List<Employee> employees = new ArrayList<>();
    private final EmployeeRepository repository;
    public PayrollService(EmployeeRepository repository) throws IOException {
        this.repository = repository;
        this.employees.addAll(repository.loadAll());
    }
    public void addEmployee(Employee emp) throws IOException {
        employees.add(emp);
        repository.saveAll(employees);
    }
    public List<Employee> filter(String department, String designation, Boolean activeStatus) {
        return employees.stream()
                .filter(e -> department == null || department.isBlank() || e.getDepartment().equalsIgnoreCase(department))
                .filter(e -> designation == null || designation.isBlank() || e.getDesignation().equalsIgnoreCase(designation))
                .filter(e -> activeStatus == null || e.isActive() == activeStatus)
                .collect(Collectors.toList());
    }
    public List<Employee> getAll() { return Collections.unmodifiableList(employees); }
}
