import java.util.Scanner;

class sellingprice {
    public static void main(String args[]) {
        Scanner A = new Scanner(System.in);
        System.out.println("enter discounted selling price");
        Double dsp = A.nextDouble();
        System.out.println("enter the discount percentage");
        Double dp = A.nextDouble();
        Double originalprice = dp / (1-dsp / 100);
        System.out.println("the original price is " + originalprice);

    }


}