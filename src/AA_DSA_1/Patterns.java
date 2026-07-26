package AA_DSA_1;

public class Patterns {
    public static void main(String[] args) {
        System.out.println("Om Namah Shivaya");
        int n = 5;
        pattern_7(n);

    }

    static void pattern_7(int n){
      for(int i=1;i<=2*n-1;i++){
          if(i<=((2*n-1)/2+1)){
              for(int j=1;j<=i;j++){
                  System.out.print("* ");
              }
          }else{
              for (int j=1;j<=2*n-i;j++){
                  System.out.print("* ");
              }
          }
          System.out.println();
      }
    }

    static void pattern_6(int n){
        pattern_4(n);
        pattern_5(n);
    }

    static void pattern_5_1(int n){
        for(int i=0;i<n;i++){
//            for(int j=n;j>=n-i;j--){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*n-(2*i+1);j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern_5(int n){
        for(int i=n;i>0;i--){
//            for(int j=n;j>=n-i;j--){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern_4_1(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i*2-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern_4(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
//            for(int j=0;j<=i*2-1+1;j++){
            for(int j=0;j<i*2+1;j++){
                System.out.print("*");

            }
            System.out.println();
        }
    }

    static void pattern_3(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
//        * * * * *
//        * * * *
//        * * *
//        * *
//        *
    static void pattern_2(int n){
       for(int i=0;i<n;i++){
           for(int j=0;j<=i;j++){
               System.out.print("* ");
           }
           System.out.println();
       }
    }


    public static void pattern_1(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

}
