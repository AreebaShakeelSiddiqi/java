import java.util.Scanner;

public class Riddle {

   static Scanner sc = new Scanner(System.in);

   public static void choose()
   {
      System.out.println("Done calculating ??? \n");
      System.out.println("Enter 1 if yes or 0 if you wanna exit game here:");

      int choice = sc.nextInt();
      if(choice==0)
      {
         System.out.println("Thank you for playing.");
         System.exit(0);
      }
   }
   public static void main(String[] args)
   {

     System.out.println("    -- Welcome to Number Game-- \n ");
     System.out.println("Think of a number dont tell just think");
     
     choose();

     System.out.println("multiply your number with 2 ");
     
     choose();

     System.out.print("In your number Add:");

     int numb = (int)(Math.random()*100);
     if(numb%2==1)
     {
        numb = numb+1;
     }
     System.out.println(numb);
     
     choose();

     System.out.println("divide your number by 2");
    
     choose();

     System.out.println("Now subract the number you tought of");

     numb = numb/2;

     choose();

     System.out.print("Your Answer is:");
     System.out.println(numb);
   } 
}
