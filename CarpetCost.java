
/**
 * CarpetCost Class calculates the cost of carpenting a room
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 11/7/2025
 */
public class CarpetCost
{

    private RoomSize size;
    private double costPerSqFt;
    /**
     * Constructor for CarpetCost class
     * @param size a RoomSize object
     * @param costPersqFt the cost of carpet per square foot
     */
    public CarpetCost(RoomSize size, double costPerSqFt)
    {
        this.size = new RoomSize(size);
        this.costPerSqFt = costPerSqFt;
    }

    /**
     * Calculates the total cost of the carpet 
     * @return total cost as area * cost per square foot
     */
    public double getCost()
    {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Returns a string with all of the carpet information
     * @return formatted string with room details
     */
    public String toString()
    {
        String output =size.toString();
        output += String.format("\nThe cost per sq ft is: $%,.2f", costPerSqFt);
        output += String.format("\nThe total cost is: $%,.2f\n" , getCost());
        return output;
    }

}