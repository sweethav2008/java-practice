import java.util.Scanner;
class salary{
    public static void main(String[]args){

        Scanner scan=new Scanner(System.in);
System.out.print("Enter your salary : ");
        int salary=scan.nextInt();
        
 System.out.print("Enter your age : ");        
        int age = scan.nextInt();
        
         
          if(salary>=20000||age<=25)
        {
            System.out.println("Eligible for loan");
            
            System.out.println("How much loan do you need? ");
            int loan=scan.nextInt();
            

            if(loan<=50000)
            {
                System.out.print("Eligible to loan");
            
            }
            else{
                System.out.print("Loan not available");
            }
        }

        scan.close();
    
    
    }
}