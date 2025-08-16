class Arrays{
    public static void main(str[] args) {
        int x[][];
        x = new int[4][];
        for(int e=0;e<x.length;e++){
            System.out.println(x[e]);
        }
        x[0] = new int[4];
        x[1] = new int[10];
        x[2] = new int [3];
        int f;
        for(int e=0;e<x.length;e++){
            for(f=0;f<x[e].length;f++){
                System.out.println(x[e][f]+" ");
            }
            System.out.println();
        }
    }
}