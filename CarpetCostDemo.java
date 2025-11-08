import java.util.Scanner;
/**
 * CarpetCostDemo class tests the RoomSize and CarpetCost classes by prompting te user for details
 * and pringing the results
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 11/7/2025
 */
public class CarpetCostDemo
{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter Room name: ");
        String name = keyboard.nextLine();

        System.out.print("Enter room Length: ");
        double length = keyboard.nextDouble();

        System.out.print("Enter room Width: ");
        double width = keyboard.nextDouble();

        System.out.print("Enter cost per square foot : ");
        double cost = keyboard.nextDouble();

        RoomSize temp = new RoomSize(name,length,width);
        CarpetCost masterRoom = new CarpetCost(temp,cost);

        System.out.println("\n" + masterRoom.toString());

        keyboard.nextLine();

        System.out.print("Enter room Name:");
        name = keyboard.nextLine();

        System.out.print("Enter room length:");
        length = keyboard.nextDouble();

        System.out.print("Enter room width:");
        width= keyboard.nextDouble();

        System.out.print("Enter Cost per square foot: ");
        cost = keyboard.nextDouble();
        CarpetCost livingRoom= new CarpetCost(new RoomSize(name , length, width), cost);

        System.out.println("\n" + livingRoom.toString());
    } 
}