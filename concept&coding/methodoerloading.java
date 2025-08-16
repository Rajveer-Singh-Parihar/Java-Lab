public class methodoerloading
 {
    int sum(int a,int b){
        return a+b;
    }

    int sum(int a,int b,int c){
        return a+b+c;
    }

    public static void main(str[] args) {
        methodoerloading obj = new methodoerloading();
        obj.sum(2,3);
        System.out.println(obj.sum(2,3,4));
        System.out.println(obj.sum(2, 30));
    }
}
