public class reversenum {
    public static void main(str[] args) {
        int num = 28479;
        int ans = 0;

        while (num>0) {
            int rem = num % 10; // divide karne ke baad rem answer ka plus
            num /= 10;

            ans = ans*10+rem; // 9*10+7 = 97  97*10+4 = 974
        }
        System.out.println(ans);
    }
}
