public class oneCatch {
    public static void main(String[] args) {
        int arr[] = new int[5];
        try {
            arr[6] = 10/0;
        } catch ( ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());

        }
    }
    }
