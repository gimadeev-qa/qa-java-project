package praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import org.mockito.Mockito;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerPriceParamTest {

    private final float bunPrice;
    private final float ingredientPrice;
    private final float expected;

    public BurgerPriceParamTest(float bunPrice, float ingredientPrice, float expected) {
        this.bunPrice = bunPrice;
        this.ingredientPrice = ingredientPrice;
        this.expected = expected;
    }

    @Parameters(name = "bun={0}, ingredient={1} -> {2}")
    public static Object[][] data() {
        return new Object[][]{
                {0f, 0f, 0f},
                {100f, 50f, 250f},
                {99.5f, 0.5f, 199.5f},
                {300f, 300f, 900f}
        };
    }

    @Test
    @DisplayName("Цена бургера считается корректно для разных входных данных")
    public void priceIsCalculatedCorrectly() {
        Bun bun = Mockito.mock(Bun.class);
        Ingredient ingredient = Mockito.mock(Ingredient.class);
        Mockito.when(bun.getPrice()).thenReturn(bunPrice);
        Mockito.when(ingredient.getPrice()).thenReturn(ingredientPrice);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        assertEquals(expected, burger.getPrice(), 0.001f);
    }
}