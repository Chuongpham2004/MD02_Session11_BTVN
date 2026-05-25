package B5.ra.entity;

import java.time.LocalDate;
import java.util.Scanner;

public class Project {
    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Employee employees;
    private Status status;

    public Project() {
    }

    public Project(String projectId, String projectName, LocalDate startDate, LocalDate endDate, Employee employees, Status status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.employees = employees;
        this.status = status;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Employee getEmployees() {
        return employees;
    }

    public void setEmployees(Employee employees) {
        this.employees = employees;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void inputData(Scanner scanner, Project[] arrProject, int index, Employee[] arrEmp, int empIndex){
        System.out.println("Enter project ID: ");
        projectId = scanner.nextLine();
        System.out.println("Enter project name: ");
        projectName = scanner.nextLine();
        System.out.println("Enter project start date (yyyy-mm-dd): ");
        startDate = LocalDate.parse(scanner.nextLine());
        System.out.println("Enter project end date (yyyy-mm-dd): ");
        endDate = LocalDate.parse(scanner.nextLine());

        while(true){
            System.out.println("Chon trang thai cua du an: ");
            System.out.println("1. PLANNING");
            System.out.println("2. RUNNING");
            System.out.println("3. FINISHED");
            System.out.println("Lua chon cua ban (1-3): ");
            try{
                int choice = Integer.parseInt(scanner.nextLine());
                switch(choice){
                    case 1:
                        this.status = Status.PLANNING;
                        break;
                    case 2:
                        this.status = Status.RUNNING;
                        break;
                    case 3:
                        this.status = Status.FINISHED;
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
    }
}
