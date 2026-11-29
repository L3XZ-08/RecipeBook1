
/**
 * Write a description of class Drink here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Drink extends Recipe
{
    // instance variables - replace the example below with your own
    private double amountOfAlcohol; //In ml
    private double glassCapacity;  // In ml
    private double percentage;
    /**
     * Constructor for objects of class Drink
     */
    public Drink()
    {
        // initialise instance variables
        this.amountOfAlcohol = amountOfAlcohol;
        glassCapacity = 350; 
        percentage = 100;
        recipeType = "Drink";
    }

    public void setAmountOfAlcohol(double newAmountOfAlcohol)
    {
        if ( newAmountOfAlcohol < 0 || newAmountOfAlcohol > 350)
        {
            throw new IllegalArgumentException("Amount of alcohol must be between 0ml and 350ml");
        }
        this.amountOfAlcohol = newAmountOfAlcohol;
    }
    public double getAmountOfAlcohol()
    {
        return amountOfAlcohol;
    }
    public String getAlcoholPercentage()
    {
        if(amountOfAlcohol != 0)
        {
            return (amountOfAlcohol/glassCapacity) * percentage + "%";
        } 
        return "This drink is alcohol free";
    }
}