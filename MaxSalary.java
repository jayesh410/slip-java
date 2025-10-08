import java.util.*;

class Employee{
    int id;
    String name;
    double salary;

    void getData(Scanner sc){

        System.out.println("Enterr id , name, salary");
        id = sc.nextInt();
        name = sc.next();
        salary = sc.nextDouble();

    }
}


class MaxSalary{
    public static void main(String args[]){
    Scanner sc = new  Scanner(System.in);

    System.out.println("Enter  the number of employee");
    int n = sc.nextInt();
    Employee emp[] = new Employee[n];
    for(int i = 0; i < n; i++){
           emp[i] = new Employee();
           emp[i].getData(sc); 
    }

    double max = emp[0].salary;
    String name = emp[0].name;
    
    for (int i = 1 ; i<n ; i++){
        if(emp[i].salary > max){
            max = emp[i].salary;
            name = emp[i].name;
        }
    }

    System.out.println("Employee with highest salary"+ name);
    }
} 
