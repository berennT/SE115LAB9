import java.io.FileWriter;
import java.nio.file.Paths;
import java.util.Formatter;
import java.util.Scanner;


public class EmployeeManager {
    private Employee[] employees;
    public void loadEmployeesFromFile(String filePath){
        Scanner sc=null;
        Scanner sc1=null;
        int sayac=0;
        int i=0;
        try{
            sc= new Scanner(Paths.get(filePath));
            while(sc.hasNextLine()){
                sayac++;
                sc.nextLine();
            }
            sc.close();
            employees=new Employee[sayac];
            sc1= new Scanner(Paths.get(filePath));
            while(sc1.hasNextLine()){
                String[] arr=sc1.nextLine().split(",\\s*");
                employees[i]=new Employee(arr[0], arr[1], arr[2]);
                i++;
            }
        } catch (Exception e) {
            System.err.println("Something went wrong");
        }finally {
            if (sc != null) {
                sc.close();
            }
            if (sc1 != null) {
                sc1.close();
            }
        }
    }
    public void displayEmployees(){
        if (employees != null) {
            for (int i = 0; i < employees.length; i++) {
                System.out.println(i + ". employees name: " + employees[i].getName());
                System.out.println(i + ". employees department: " + employees[i].getDepartment());
                System.out.println(i + ". employees email: " + employees[i].getEmail());
            }
        }
    }
    public void addEmployee(String name, String department, String email){
        Employee a= new Employee(name, department, email);
        if(employees==null){
            employees= new Employee[1];
            employees[0]=a;
        }
        else{
            int newLength=employees.length+1;
            Employee[] b= new Employee[newLength];
            for(int i=0;i<employees.length;i++){
                b[i]=employees[i];
            }
            b[employees.length]=a;
            employees=b;
        }
        Formatter f=null;
        FileWriter fw=null;
        try{
            fw=new FileWriter("q3.txt",true);
            f= new Formatter(fw);
            f.format("%s, %s, %s\n", employees[employees.length-1].getName(),employees[employees.length-1].getDepartment(),employees[employees.length-1].getEmail());
            fw.close();
        }catch(Exception ex){
            System.err.println("Something went wrong");
        }finally {
            if (f != null){
                f.close();
            }
        }
    }
    public void searchEmployee(String name){
        if (employees == null) return;
        for(int i=0;i<employees.length;i++){
            if(employees[i].getName().equals(name)){
                System.out.println("This employee is in the array");
                System.out.println("Employees name: " + employees[i].getName());
                System.out.println("Employees department: " + employees[i].getDepartment());
                System.out.println("Employees email: " + employees[i].getEmail());
            }
        }
    }

}
