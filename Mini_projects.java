import java.util.Scanner;

public class Mini_projects {
    public static void main(String[] args)
    {
        // Random number guesser by user

        Scanner numb = new Scanner(System.in);

        int myNumb = (int)(Math.random()*100);
        int userNumb = 0;
        do
        {
            System.out.println("Guess my number:");
            userNumb = numb.nextInt();

            if(userNumb == myNumb)
            {
                System.out.println(" yeahhhhh CORRECT");
                break;
            }
            else if( userNumb > myNumb)
            {
                System.out.println("Your Number is Greater than my Number");
            }
            else 
            {
                System.out.println("Your number is smaller");
            }
            

        }while(userNumb>=0);

        System.out.println("Thank you for playing");

        System.out.print("My number was:");
        System.out.println(myNumb);

        numb.close();
    }
}
