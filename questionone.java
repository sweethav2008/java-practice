import java.util.Scanner;
class questionone{
    public static void main(String[]args){

        Scanner scan=new Scanner(System.in);
            
            String name =scan.nextLine();
            int age=scan.nextInt();

            System.out.println("My name is" +name);
            System.out.println("My age is" +age);

            scan.close();
            
    }
}