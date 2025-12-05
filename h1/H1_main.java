public class H1_main {
 public static void main(String[] args) {
     Zahl z = new Zahl();

    z.num = -143;
    z.setEven();
    z.setPositive();
    z.setSmall();

    System.out.println(z.even);     
    System.out.println(z.positive); 
    System.out.println(z.small);    
 }
}
