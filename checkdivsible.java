import java.util.Scanner;
class checkdivisible{
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);

        int num=scan.nextInt();

        if(num%3==0 &&num%5==0)
        {
            System.out.print("Divisible by 3 and 5");
        }
        else
        {
            System.out.print("Not divisible by 3 and 5");
        }
        
        scan.close();
}    }
