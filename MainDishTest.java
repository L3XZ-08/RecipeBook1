

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class MainDishTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class MainDishTest
{
    /**
     * Default constructor for test class MainDishTest
     */
    public MainDishTest()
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
    public void TestContainsProtein()
    {
        MainDish Alfredo = new MainDish();
        Alfredo.setAllIngredients(new java.util.ArrayList<String>(java.util.Arrays.asList("Chicken","Pasta")));
        assertEquals("This recipe contains [Chicken, Pasta]", Alfredo.getAllIngredients());
        assertEquals(true, Alfredo.ContainsProtein());
    }
}
