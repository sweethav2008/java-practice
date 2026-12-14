class nestes{
    public static void main(String[]args){
        boolean kfc=true;
        boolean chicken=true;
        boolean pepsi=false;
        
        //Nested =if inside many if condtions

        if(kfc)
        {
            System.out.println("Enter into kfc");

            if(chicken)
                {
                    System.out.println("Eat chicken");

                    if(pepsi)
                    {
                        System.out.println("Drink pepsi");
                    }
            }        }
    }
}