package ui;
import model.*;
import repository.EmployeeRepository;
import service.PayrollService;
import java.math.BigDecimal;
import java.util.Scanner;
public class PayrollApp {
    public static void main(String[] args) throws Exception {
        PayrollService service = new PayrollService(new EmployeeRepository("employees.csv"));
        if (service.getAll().isEmpty()) {
            service.addEmployee(new FullTimeEmployee("E101", "Aarav Sharma", "Engineering", "Senior Dev", true, new BigDecimal("6500"), 1));
            service.addEmployee(new HourlyEmployee("E102", "Priya Nair", "Support", "Analyst", true, new BigDecimal("35"), new BigDecimal("160"), 2));
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. View Payroll Report  2. Add Employee  3. Filter by Dept  4. Exit");
            String choice = sc.nextLine();
            switch (choice) {
                case "1" -> service.getAll().forEach(PayrollApp::printPayslip);
                case "2" -> addEmployeeFlow(sc, service);
                case "3" -> {
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    service.filter(dept, null, null).forEach(PayrollApp::printPayslip);
                }
                case "4" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }
    private static void addEmployeeFlow(Scanner sc, PayrollService service) {
        try {
            System.out.print("Type (1=FullTime, 2=Hourly): ");
            String type = sc.nextLine();
            System.out.print("ID: "); String id = sc.nextLine();
            System.out.print("Name: "); String name = sc.nextLine();
            System.out.print("Department: "); String dept = sc.nextLine();
            System.out.print("Designation: "); String desig = sc.nextLine();
            if (type.equals("1")) {
                System.out.print("Monthly Salary: ");
                BigDecimal sal = new BigDecimal(sc.nextLine());
                System.out.print("Unpaid Absence Days: ");
                int abs = Integer.parseInt(sc.nextLine());
                service.addEmployee(new FullTimeEmployee(id, name, dept, desig, true, sal, abs));
            } else {
                System.out.print("Hourly Rate: ");
                BigDecimal rate = new BigDecimal(sc.nextLine());
                System.out.print("Hours Worked: ");
                BigDecimal hrs = new BigDecimal(sc.nextLine());
                System.out.print("Late Arrivals: ");
                int late = Integer.parseInt(sc.nextLine());
                service.addEmployee(new HourlyEmployee(id, name, dept, desig, true, rate, hrs, late));
            }
            System.out.println("Employee saved.");
        } catch (Exception e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }
     private static void printPayslip(Employee e) {
        System.out.printf("[%s] %s (%s - %s) | Gross: $%s | Penalty: -$%s | Net Pay: $%s%n",
                e.getId(), e.getName(), e.getDepartment(), e.getDesignation(),
                e.calculateGrossPay(), e.calculateAttendancePenalty(), e.calculateNetPay());
    }
}
