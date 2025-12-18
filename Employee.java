public class Employee {
    private String name;
    private String department;
    private String email;
    public Employee(String a, String b, String c){
        name=a;
        department=b;
        email=c;
    }
    public String getName(){
        return  name;
    }
    public String getDepartment(){
        return department;
    }
    public String getEmail(){
        return email;
    }
    public void setName(String a){
        name =a;
    }
    public void setDepartment(String a){
        department=a;
    }
    public void setEmail(String a){
        email=a;
    }
    public String toString() {
        return name + " " + department + " " + email;
    }


}
