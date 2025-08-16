public class Array2 {
    public static void main(str[] args) {
        int x[];
        x = new int[3];
        x[0] = 10;
        x[1] = 20;
        x[2] = 30;

        int t[];
        t = new int[5];
        for(int j=0; j<x.length;j++){
            t[j] = x[j];
        x=t;
        x[3] = 30;
        x[4] = 100;
        for(int e=0; e<x.length;e++){
            System.out.println(e);
        }
        }
    }
}