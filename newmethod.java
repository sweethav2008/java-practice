import java.util.Scanner;
class newmethod{
    public static void main(String[]args){
         Scanner scan=new Scanner(System.in);
//integer
         int a= scan.nextInt();

         System.out.println(a);

         scan.nextLine();


//String
         String name=scan.nextLine();

         System.out.println(name);

         scan.close();
    }
}