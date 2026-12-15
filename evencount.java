class evencount{
    public static void main(String[]args){

        int evencount=0;
        for(int i=1;i<=20;i=i+1)
        {
            if(i%2==0)
            {
                evencount=evencount+1;
            }
            else
            {
                System.out.println("Odd number:"+i);
            }
            
        }
        System.out.println(evencount);
    }
}