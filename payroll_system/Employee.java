public class Employee{
    private String employeeID, firstName, lastName, nrc;
    double grossSalary;

    public Employee(String employeeID, String firstName, String lastName, String nrc, double grossSalary){
        this.employeeID = employeeID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.nrc = nrc;
        this.grossSalary = grossSalary;
    }

    //GETTERS
    public String getEmployeeID(){
        return employeeID;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getNrc(){
        return nrc;
    }

    public double getGrossSalary(){
        return grossSalary;
    }

    //SETTERS

    public void setFirstName(String firstName){
        if (firstName == null || firstName.isEmpty()) {
            System.out.println("First name cannot be blank");
        }else{
            this.firstName = firstName;
        }
    }

    public void setLastName(String lastName){
        if (lastName == null || lastName.isEmpty()) {
            System.out.println("Last name cannot be blank");
        }else{
            this.lastName = lastName;
        }
    }

    public void setGrossSalary(double grossSalary){
        if (grossSalary < 0) {
            System.out.println("Gross Salary cannot be negative");
        }else{
            this.grossSalary = grossSalary;
        }
    }

    public void displayInfo(){
        System.out.println("========== EMPLOYEE DETAILS ============== ");
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Name: " + getFirstName() +" " + getLastName());
        System.out.println("NRC: " + getNrc());
        System.out.println("Gross Salary: ZMW " + getGrossSalary());
    }

    
}