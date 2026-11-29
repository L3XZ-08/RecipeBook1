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
    
    /**
     * Constructor for objects of class MainDish
     */
    public MainDish()
    {
       meat = new String [] {"Chicken","Beef","Pork","Lamb","Fish"};
       recipeType = "MainDish";
       ingredients = new ArrayList<String>();
       
    }
    public boolean ContainsProtein()
    {
        for (String m: meat){
            if (this.ingredients.contains(m)){
                return true;
            }
        }
        return false;
    }
}