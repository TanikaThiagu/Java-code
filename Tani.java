import java.util.Scanner;
class Tani{
   public static void main(String[] args) {
   int digit ;
   Scanner ip = new Scanner(System.in);
   int num = ip.nextInt();
     while(num!=0){
      digit=num%10;
      System.out.println(digit);
      num=num/10;
     }
     ip.close();
   }
}