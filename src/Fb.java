public class Fb {

    public static void main(String[] args) {


        int n=0;
        int m=1;

        int sum=0;

        System.out.print(n+" "+m+" ");


        for(int i=2;i<=15;i++) {

            sum=n+m;

            System.out.print(sum+" ");

            n=m;
            m=sum;

        }


    }
}
