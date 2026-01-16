public class NAPSAEmployee extends Employee {
    private boolean isRegistered;
    private String napsaNumber;
    private double employeeNapsaContribution, employerNapsaContribution, totalContribution = 0.00, netPay = 0.00;

    public NAPSAEmployee(String napsaNumber, String employeeID, String firstName, String lastName,double grossSalary, double employeeNapsaContribution, boolean isRegistered, String nrc) {
        super(employeeID, firstName, lastName, nrc, grossSalary);
        this.isRegistered = isRegistered;
        this.napsaNumber = napsaNumber;
        this.employeeNapsaContribution = employeeNapsaContribution;
        this.employerNapsaContribution = employerNapsaContribution;
    }

  public void calculateNAPSAContribution(){
    if (isRegistered) {
       
        employeeNapsaContribution = getGrossSalary() * 0.05;
        employerNapsaContribution = getGrossSalary() * 0.05;

        totalContribution = employeeNapsaContribution + employerNapsaContribution;

    } else{
        System.out.println("Must be a member to contribute.");
        employeeNapsaContribution = 0.00;
        employerNapsaContribution = 0.00;
    }
  }

  public void calculateNetSalary(){
   
    if(isRegistered){
       netPay = getGrossSalary() - employeeNapsaContribution;
    }else{
        System.out.println("Must be a member to show net salary");
    }
  }
  @Override
  public void displayInfo(){
    super.displayInfo();
    System.out.println("NAPSA Membership status: " + isRegistered);
    System.out.println("NAPSA Contribution ZMW " + totalContribution);
    System.out.println("Net Salary: ZMW " + netPay);

  }

  //GETTERS

  public boolean getIsRegistered(){
    return isRegistered;
  }

  public String getNapsaNumber(){
    return napsaNumber;
  }

  public double getNapsaContribution(){
    return totalContribution;
  }

  public double getNetSalary(){
    return netPay;
  }

  //SETTERS
  public void setIsRegistered(boolean isRegistered){
    this.isRegistered = isRegistered;
  }

  
}
