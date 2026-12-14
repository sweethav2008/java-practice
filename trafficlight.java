import java.util.Scanner;
class trafficlight{
    public static void main(String[]args){
    
        Scanner scan=new Scanner(System.in);

        String trafficlight=scan.nextLine();

        if(trafficlight.equals("Red"))
        {
            System.out.print("STOP");
        }
        else if(trafficlight.equals("Yellow"))
        {
            System.out.print("WAIT");
        }
        else if(trafficlight.equals("Green"))
        {
            System.out.print("GO");
        }
     
        scan.close();
    
    }
}