public class PayrollSystem {
    public static void main(String[] args) {
        System.out.println("====== Welcome to GatPay Systems ===========");
        Employee emp1 = new Employee("gp-0001","Kondwani","Tembo","234988/11/1",87405.89);
        Employee emp2 = new Employee("gp-0002","Emily","Mulenga","786123/71/1",25987.65);

       
       

        //BEFORE RAISE
         emp1.displayInfo();
        

        //SETTING NEW VALUE, RAISE BY 10%
        emp1.setGrossSalary(emp1.getGrossSalary() * 1.10);

        
        //AFTER RAISE
        emp1.displayInfo();

        //SETTER VALIDATION TEST
        emp2.setGrossSalary(emp2.getGrossSalary() - 40000.89);
    }
}
