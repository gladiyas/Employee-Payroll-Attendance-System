package model;
import java.math.BigDecimal;
import java.math.RoundingMode;
public abstract class Employee {
    private final String id;
    private String name;
    private String department;
    private String designation;
    private boolean active;
    public Employee(String id, String name, String department, String designation, boolean active) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.active = active;
    }
    public abstract BigDecimal calculateGrossPay();
    public abstract BigDecimal calculateAttendancePenalty();
    public abstract String getEmployeeType();
    public abstract String toCsvRow();
    public BigDecimal calculateTax(BigDecimal grossAfterPenalty) {
        BigDecimal rate = grossAfterPenalty.compareTo(new BigDecimal("5000")) < 0
                ? new BigDecimal("0.10")
                : new BigDecimal("0.20");
        return grossAfterPenalty.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
   public BigDecimal calculateNetPay() {
        BigDecimal gross = calculateGrossPay();
        BigDecimal penalty = calculateAttendancePenalty();
        BigDecimal taxable = gross.subtract(penalty).max(BigDecimal.ZERO);
        BigDecimal tax = calculateTax(taxable);
        return taxable.subtract(tax).setScale(2, RoundingMode.HALF_UP);
    }
   public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public boolean isActive() { return active; }
}
