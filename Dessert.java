import java.util.ArrayList;
import java.util.Arrays;
/**
 * Write a description of class Dessert here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Dessert extends Recipe
{
    private String recipe;
    private boolean gluten;
    /**
     * Constructor for objects of class Dessert
     */
    public Dessert(String recipe)
    {
        this.recipe = recipe;
        recipeType = "Dessert";
    }
    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public boolean isGluten()
    {
        if(recipe.contains("gluten") || 
           recipe.contains("wheat") ||
           recipe.contains("barley")||
           recipe.contains("rye"))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}



