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
        String [] meat = {"Chicken","Beef","Pork","Lamb","Fish"};
       
    }
    public boolean ContainsProtein()
    {
        int i = 0;
        for(i = 0; i <= ingredients.size(); i++){
            if(ingredients.contains(meat)) {
                return true;
            }
        }
        return false;
    }
}