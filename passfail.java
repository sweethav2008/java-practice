import java.util.Scanner;
class passfail{
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);
        int marks=scan.nextInt();

        if(marks>34){
            System.out.print("PASS");
        }  
        else
        {
            System.out.print("FAIL");
        }
        scan.close();
        
    }

    }