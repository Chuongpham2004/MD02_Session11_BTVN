package B5.ra.entity;

import java.util.Scanner;

public class ProjectManagement {
    public static Employee[] employees = new Employee[100];
    public static int empIndex = 0;

    public static Project[] projects = new Project[100];
    public static int projectIndex = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("\n======== HE THONG QUAN LY DU AN ===========");
            System.out.println("1. Quan ly nhan vien");
            System.out.println("2. Quan ly du an");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("Lua chon cua ban: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        employeeMenu(scanner);
                        break;
                    case 2:
                        projectMenu(scanner);
                        break;
                    case 0:
                        System.out.println("Cảm ơn bạn đã sử dụng hệ thống");
                        System.exit(0);
                    default:
                        System.err.println("Lỗi: Vui lòng nhập số nguyên!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Vui lòng nhập số nguyên!");
            }
        } while (true);
    }

    public static void employeeMenu(Scanner scanner) {
        boolean isExit = false;
        while (!isExit) {
            System.out.println("\n======== QUAN LY NHAN VIEN ===========");
            System.out.println("1. Them nhan vien moi");
            System.out.println("2. Hien thi danh sach nhan vien");
            System.out.println("3. Sua thong tin nhan vien theo ma");
            System.out.println("4. Xoa nhan vien theo ma");
            System.out.println("0. Quay lai menu chinh");
            System.out.println("Lua chon cua ban: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        addEmployee(scanner);
                        break;
                    case 2:
                        displayAllEmployees();
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 0:
                        isExit = true;
                        break;
                    default:
                        System.err.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Loi: Vui long nhap so!");
            }
        }
    }

    public static void addEmployee(Scanner scanner) {
        if (empIndex >= employees.length) {
            System.err.println("Danh sach nhan vien da day!");
            return;
        }
        System.out.println("\nNhap thong tin nhan vien moi:");
        Employee newEmp = new Employee();
        newEmp.inputData(scanner, employees, empIndex);
        employees[empIndex++] = newEmp;
        System.out.println("=> Them nhan vien moi thanh cong");
    }

    public static void displayAllEmployees() {
        if (empIndex == 0) {
            System.err.println("Chua co nhan vien nao trong he thong!");
            return;
        }

        System.out.println("\n======== DANH SACH NHAN VIEN ===========");
        for (int i = 0; i < empIndex; i++) {
            employees[i].displayData();
            System.out.println("-----------------------------------");
        }
    }

    public static void projectMenu(Scanner scanner) {
        boolean isExit = false;
        while (!isExit) {
            System.out.println("\n======== QUAN LY DU AN ===========");
            System.out.println("1. Them du an moi");
            System.out.println("2. Hien thi danh sach du an");
            System.out.println("3. Phan cong nhan vien vao du an");
            System.out.println("0. Quay lai menu chinh");
            System.out.println("Lua chon: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 0:
                        isExit = true;
                        break;
                    default:
                        System.err.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Loi: Vui long nhap so!");
            }
        }
    }

    public static int getEmpIndexById(String employeeId) {
        for (int i = 0; i < empIndex; i++) {
            if (employees[i].getEmployeeId().equals(employeeId)) {
                return i;
            }
        }
        return -1;
    }

    public static void updateEmployee(Scanner scanner) {
        System.out.println("\nNhap ma nhan vien can sua thong tin: ");
        String employeeId = scanner.nextLine();
        System.out.println("\n======== SUA THONG TIN NHAN VIEN ===========");
        int index = getEmpIndexById(employeeId);
        if (index == -1) {
            System.err.println("Khong tim thay nhan vien co ma " + index);
            return;
        }
        boolean isNotExit = true;
        do {
            System.out.println("1. Sua ten nhan vien");
            System.out.println("2. Sua vai tro nhan vien");
            System.out.println("3. Sua luong nhan vien");
            System.out.println("0. Quay lai menu quan ly nhan vien");
            System.out.println("Lua chon cua ban: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("Nhap ten moi cho nhan vien: ");
                        String newName = scanner.nextLine();
                        employees[index].setEmployeeName(newName);
                        System.out.println("=> Cap nhat ten nhan vien thanh cong!");
                        break;
                    case 2:
                        System.out.println("Nhap chuc vu moi cho nhan vien: ");
                        Role newRole = Role.valueOf(scanner.nextLine());
                        employees[index].setRole(newRole);
                        System.out.println("=> Cap nhat chuc vu nhan vien thanh cong!");
                        break;
                    case 3:
                        System.out.println("Nhap luong moi cho nhan vien: ");
                        double newSalary = Double.parseDouble(scanner.nextLine());
                        employees[index].setSalary(newSalary);
                        System.out.println("=> Cap nhat luong nhan vien thanh cong!");
                        break;
                    case 0:
                        isNotExit = false;
                        break;
                    default:
                        System.err.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Loi: Vui long nhap so!");
            }
        } while (isNotExit);
    }

    public static void deleteEmployee(String employeeId) {
        int deleteIndex = getEmpIndexById(employeeId);
        if (deleteIndex == -1) {
            System.err.println("Khong tim thay nhan vien co ma " + employeeId);
            return;
        }

        for (int i = deleteIndex; i < empIndex - 1; i++) {
            employees[i] = employees[i + 1];
        }

        employees[empIndex - 1] = null;
        empIndex--;
        System.out.println("=> Xoa nhan vien thanh cong!");
    }
}
