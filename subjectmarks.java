import java.util.Scanner;
class subjectmarks{
public static void main(String[]args){

    Scanner scan=new Scanner(System.in);


    int s1=scan.nextInt();
    int s2=scan.nextInt();
    int s3=scan.nextInt();
    int s4=scan.nextInt();
    int s5=scan.nextInt();

    int total =s1+s2+s3+s4+s5;
    int average = total/5;

    if(average<35)
    {
        System.out.print("Additional class required.");
    }
    else
    {
        System.out.print("Good to go.");
    }

    scan.close();
}
}