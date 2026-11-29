import java.util.ArrayList;
import java.util.List;
/**
 * Write a description of class Recipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Recipe
{
    // instance variables - replace the example below with your own
    private int time;
    private int cookingTime;
    public ArrayList<String> ingredients;
    private int servings;
    public String recipeType;
    /**
     * Constructor for objects of class Recipe
     */
    public Recipe()
    {
      time = 30;
      this.cookingTime = cookingTime;
      this.servings = servings;
      ingredients = new ArrayList<String>();
      recipeType = "Recipe";
    }
    public void setCookingTime(int newCookingTime)
    {
        this.cookingTime = newCookingTime;
    }
    public void setAmountOfServings(int newServings)
    {
        this.servings = newServings;
    }
    public void setAllIngredients(ArrayList<String> ingredients)
    {
        this.ingredients = ingredients;
        //new java.util.ArrayList<String>(java.util.Arrays.asList
    }
    public String getAllIngredients()
    {
        return "This recipe contains " + ingredients;
    }
    public int amountOfServings()
    {
        return servings;
    }
    public String getRecipeType()
    {
        return recipeType;
    }
    public boolean isQuickToPrepare()
    {
        if (cookingTime <= time)
        {
           return true;
        }
        else
        {
            return false;
        }
    }
}