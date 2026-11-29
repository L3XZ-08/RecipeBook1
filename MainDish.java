import java.util.ArrayList;
import java.util.Arrays;
/**
 * Write a description of class MainDish here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MainDish extends Recipe
{
    // instance variables - replace the example below with your own
    private String [] meat;
    private String item;

    /**
     * Constructor for objects of class MainDish
     */
    public MainDish(String item)
    {
       meat = new String [] {"Chicken","Beef","Pork","Lamb","Fish"};
       recipeType = "MainDish";
       ingredients = new ArrayList<String>();
       ingredients.add(item);
       this.item = item;
    }
    public boolean ContainsProtein()
    {
        for (String food : ingredients){
            if(food.equals("Chicken") || food.equals("Beef") || food.equals("Pork") || food.equals("Lamb") || food.equals("Fish")) {
                return true;
            }
        }
        return false;
    }
}