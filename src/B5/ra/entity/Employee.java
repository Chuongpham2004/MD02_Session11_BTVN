package B5.ra.entity;


import java.util.Scanner;

public class Employee {
    private String employeeId;
    private String employeeName;
    private Role role;
    private double salary;

    public Employee() {
    }

    public Employee(String employeeId, String employeeName, Role role, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void inputData(Scanner scanner, Employee[] arrEmp, int index) {
        System.out.println("Enter employee ID:");
        employeeId = scanner.nextLine();
        System.out.println("Enter employee name:");
        employeeName = scanner.nextLine();

        while(true){
            System.out.println("Chon vi tri cong viec (Role): ");
            System.out.println("1. DEV");
            System.out.println("2. TESTER");
            System.out.println("3. PM");
            System.out.println("4. BA");
            System.out.println("Lua chon cua ban (1-4): ");

            try{
                int choice = Integer.parseInt(scanner.nextLine());
                switch(choice){
                    case 1:
                        this.role = Role.DEV;
                        break;
                    case 2:
                        this.role = Role.TESTER;
                        break;
                    case 3:
                        this.role = Role.PM;
                        break;
                    case 4:
                        this.role = Role.BA;
                        break;
                        default:
                            System.err.println("Lua chon khong hop le. Vui long chon lai!");
                            continue;
                }
                break;
            }catch(NumberFormatException e){
                System.err.println("Loi: Vui long nhap so nguyen!");
            }
        }

        System.out.println("Enter employee salary:");
        salary = Double.parseDouble(scanner.nextLine());
    }

    public void displayData(){
        System.out.printf("Employee ID: %s, Name: %s, Role: %s, Salary: %.2f\n", employeeId, employeeName, role, salary);
    }
}
