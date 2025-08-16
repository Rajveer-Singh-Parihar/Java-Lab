public class pattern5 {
    public static void main(str[] args) {
        int i,j,k;
        for(i=1;i<=5;i++) //rows
        {
            for(j=i;j<i;j++){
                System.out.print(" "); // space
            }

            for(k=i;k<=5;k++){  // column 1<=1 *****/2<=5/*** */3<=5/** */4<=5/* */5<=5/* 
                System.out.print("* ");
            }
            System.out.println("\n");
        }
    }
}
