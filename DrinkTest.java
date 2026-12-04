

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class DrinkTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class DrinkTest
{
    /**
     * Default constructor for test class DrinkTest
     */
    public DrinkTest()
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
    public void TestgetAlcoholPercentage()
    {
        Drink drink1 = new Drink();
        drink1.setAmountOfAlcohol(175);
        assertEquals("50.0%", drink1.getAlcoholPercentage());
    }
}
