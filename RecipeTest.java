

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class RecipeTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class RecipeTest
{
    /**
     * Default constructor for test class RecipeTest
     */
    public RecipeTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void TestIngredients()
    {
        Recipe Recipe1 = new Recipe();
        Recipe1.setAllIngredients(new java.util.ArrayList<String>(java.util.Arrays.asList("Carrot", "Potato")));
        assertEquals("This recipe contains [Carrot, Potato]", Recipe1.getAllIngredients());
    }

    @Test
    public void TestServings()
    {
        Recipe Recipe2 = new Recipe();
        Recipe2.setAmountOfServings(5);
        assertEquals(5, Recipe2.amountOfServings());
    }

    @Test
    public void TestQuickToPrepare()
    {
        Recipe Recipe3 = new Recipe();
        Recipe3.setCookingTime(55);
        assertEquals(false, Recipe3.isQuickToPrepare());
    }
}


