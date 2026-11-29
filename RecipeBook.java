import java.lang.String;
/**
 * Write a description of class RecipeBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RecipeBook


{
    // instance variables - replace the example below with your own
    private Recipe r;
    private String authors;
    private int pages;
    private String year;
    private String recipeType;
    /**
     * Constructor for objects of class RecipeBook
     */
    public RecipeBook()
    {
        Recipe r = new Recipe();
        authors = "Denerlds and David";
        year = "2026";
        pages = 30;
        recipeType = "Main Dish, Desserts and Drinks";
    }

    public String getBookAuthors()
    {
        return authors;
    }
    public int getBookPages()
    {
        return pages;
    }
    public String getYearPublished()
    {
        return year;
    }
    public String getAllRecipes()
    {
        return recipeType;
    }
}