package B3;

public class Main {
    public static Employee[] employees = new Employee[3];
    public static void main(String[] args) {
        employees[0] = new FullTimeEmployee(1, "Alice", 5000);
        employees[1] = new PartTimeEmployee(2, "Bob", 20, 100);
        employees[2] = new FullTimeEmployee(3, "Charlie", 6000);

        for(Employee e : employees){
            e.showInfo();
            e.calculateSalary();
            System.out.println("Salary: " + e.calculateSalary());
            if(e instanceof BonusEligible){
                BonusEligible b = (BonusEligible)e;
                b.calculateBonus();
                System.out.println("Bonus: " + b.calculateBonus());
            }else{
                System.out.println("No bonus for this employee.");
            }
        }
    }
}
