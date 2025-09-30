package Ass;

public class Member {
    
    int age = 1;
    long phoneNumber = 123456789;
    double salary = 25000.00;
    
    public void memberDetails() {
        System.out.println("Member details are entered");
    }

    public class Employee extends Member {
        public void employee() {
            System.out.println("Employee is Mukesh");
        }
    }

    public class Manager extends Member {
        public void manager() {
            System.out.println("Manager is Naidu");
        }
    }

    public static void main(String[] args) {
        Member m = new Member();
        System.out.println(m.age);
        System.out.println(m.phoneNumber);
        System.out.println(m.salary);
        
        m.memberDetails();
        
        Employee e = m.new Employee();
        e.employee();
        
        Manager manager = m.new Manager();
        manager.manager();
    }
}
