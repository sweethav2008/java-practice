import java.util.Scanner;
class arrayten{
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);

        int[]num=new int[10];

        System.out.println("Enter 10 numbers : ");
        for(int i=0;i<=9;i=i+1)
        {
            num[i]=scan.nextInt();
        }

        System.out.println("The numbers are : ");
        for(int i=0;i<=9;i=i+1)
        {
            System.out.println(num[i]);
        }

        scan.close();
    }
}