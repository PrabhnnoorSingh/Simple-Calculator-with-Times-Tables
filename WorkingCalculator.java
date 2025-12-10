//Importing the Scanner class;
import java.util.Scanner;
//Iniating the class
class WorkingCalculator{
    //using the main method
    public static void main(String[]args){
        //using scanner for input
        Scanner scanner = new Scanner(System.in);

        //asking for the type of operation to be performed in the console
        System.out.print("what Operation do you want to perform?(sum, sub, div, mul, rem, table):\n ");
        String operation = scanner.nextLine();

        //asking for the first number
        System.out.print("Enter the first number: ");
        double Number1 = scanner.nextDouble();
        scanner.nextLine();

        //asking for the second number and if the operation is table then skipping this
        double Number2 = 0;
        if(!operation.equals("table")){
        System.out.print("Enter the second number: ");
        Number2 = scanner.nextDouble();
        scanner.nextLine();
        }

        //using the if else statements to perform the arithmatic operations
        if (operation.equals("sum")){
            System.out.printf("%f + %f = %f",Number1,Number2,Number1 + Number2);   
        }
        else if (operation.equals("sub")){
            System.out.printf("%f - %f = %f",Number1,Number2,Number1 - Number2);
        }
        else if (operation.equals("div")){
            if (Number2 == 0){
                System.out.println("Number can not be divided.");
            }
            else if (Number1 == 0){
                System.out.println("Number can not be divided.");
            }
            else {
            System.out.printf("%f / %f = %f",Number1,Number2,Number1 / Number2);
            }
        }
        else if (operation.equals("mul")){
            System.out.printf("%f * %f = %f",Number1,Number2,Number1 * Number2);
        }
        else if (operation.equals("rem")){
            System.out.printf("%f % %f = %f",Number1,Number2,Number1 % Number2);
        }
        else if(operation.equals("table")){
            //using for loop to generate the times table
            for(int multiplier = 1; multiplier <=10; multiplier++){
                System.out.printf("%d X %d = %d \n",(int)Number1, multiplier, (int)Number1*multiplier);
            }
        }
        else {
            //if anything doesn't apply then the operation is not possible
            System.out.println("Operation not possible.");
        }
        //closing the scanner
        scanner.close();
    }
}