import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FoodTest {

    @Test
    public void testThatTheFoodTypesExpectedAreGotten(){

        assertEquals("fruit", Food.APPLE.getFruitType());
        assertEquals("vegetable", Food.CARROT.getFruitType());

    }

    @Test
    public void testThatAppleHas52Calories() {
        assertEquals(52, Food.APPLE.getCalories());
    }

    @Test
    public void testThatFoodHasThreeConstants() {
        assertEquals(3, Food.values().length);
    }
}
