public class pattern4 {
    public static void main(str[] args) {
        int i,j,k;
        for(i=1;i<=5;i++) //rows
        {
            for(j=i;j<5;j++){
                System.out.print(" "); // space
            }

            for(k=1;k<=i;k++){  // column 1<=1 *****/2<=5/*** */3<=5/** */4<=5/* */5<=5/* 
                System.out.print("* ");
            }
            System.out.println("\n");
        }
    }
}
