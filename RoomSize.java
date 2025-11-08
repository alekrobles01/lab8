
/**
 * RoomSize class stores information about a rooms name,length and width.
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 11/7/2025
 */
public class RoomSize
{
    private String name;
    private double length;
    private double width;

    /**
     * Constructor that initializes a RoomSize object
     * @param inName the name of the room
     * @param inLen the length of the room
     * @param inWidth the width of the room
     */
    public RoomSize(String inName , double inLen,double inWidth)
    {
        name = inName;
        length = inLen;
        width = inWidth;

    }

    /**
     * Copy constructor for RoomSize
     * @param object2 another RoomSIze object to copy
     */
    public RoomSize(RoomSize object2)
    {
        name = object2.name;
        length = object2.length;
        width = object2.width;

    }

    /**
     * Calculates the area of the room
     * @return the area from length * width
     */
    public double getArea()
    {
        return length * width;

    }

    /**
     * Returns a string representing the room information
     * @return formatted string with name,length,width and area
     */
    public String toString()
    {
        String output = String.format("Room Name: %s%nLength: %.1f%nWidth: %.1f%nArea: %.2f",name, length, width, getArea());
        return output;
    }
}
