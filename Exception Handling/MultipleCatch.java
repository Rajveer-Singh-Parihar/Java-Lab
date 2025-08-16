public class MultipleCatch {
    public static void main(String[] args) {
        int arr[] = new int[5];

        try{
            System.out.println("I am the first try block");
        try {
            arr[6] = 10;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }catch(Exception e){
        System.out.println(e.getMessage());
    }
    finally{
        System.out.println("Me Hamesa Execute honga");
    }
}
}