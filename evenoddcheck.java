import java.util.Scanner;
class evenoddcheck{
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);

        int num=scan.nextInt();

        if(num%2==0)
        {
            System.out.print("Num is Even");
        }
        else
        {
            System.out.print("Num is Odd");
        }
        scan.close();

    }
}