public class demoOne {
        public static void main(String[] args) {
            int x,y,z;
            x=10;
            y=0;
            try{
                z=x/y;
                System.out.println("z");
            }catch(NumberFormatException e){
                System.out.println(e.getMessage());
            }
            System.out.println("Thank you");
        }
    }
    
