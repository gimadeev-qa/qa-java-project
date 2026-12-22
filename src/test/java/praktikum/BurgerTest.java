package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.StrictStubs.class)
public class BurgerTest {

    @Mock private Bun bun;
    @Mock private Ingredient sauce;
    @Mock private Ingredient filling;

    private Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    @DisplayName("setBuns сохраняет булку")
    public void setBunsStoresBun() {
        burger.setBuns(bun);
        assertSame(bun, burger.bun);
    }

    @Test
    @DisplayName("addIngredient размер списка ингредиентов")
    public void addIngredientIncreasesSize() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        assertEquals(2, burger.ingredients.size());
    }

    @Test
    @DisplayName("addIngredient добавляет ингредиент в конец списка")
    public void addIngredientAppendsToList() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        assertSame(filling, burger.ingredients.get(1));
    }
    @Test
    @DisplayName("removeIngredient уменьшает размер списка ингредиентов")
    public void removeIngredientDeDecreasesSize() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    @DisplayName("removeIngredient удаляет ингредиент по индексу")
    public void removeIngredientDeletesByIndex() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.removeIngredient(0);
        assertSame(filling, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("moveIngredient ставит ингредиент на новую позицию")
    public void moveIngredientPlacesElementAtNewIndex() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.moveIngredient(0, 1);
        assertSame(filling, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("moveIngredient сдвигает элемент на освободившееся место")
    public void moveIngredientShiftsOtherElement() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.moveIngredient(0, 1);
        assertSame(sauce, burger.ingredients.get(1));
    }

    @Test
    @DisplayName("getPrice: 2 булки + ингредиенты")
    public void getPriceSumsTwoBunsAndIngredients() {
        when(bun.getPrice()).thenReturn(100f);
        when(sauce.getPrice()).thenReturn(50f);
        when(filling.getPrice()).thenReturn(25f);
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        assertEquals(275f, burger.getPrice(), 0.001f);
    }

    @Test
    @DisplayName("getPrice без ингредиентов равен цене двух булок")
    public void getPriceWithoutIngredientsIsTwoBuns() {
        when(bun.getPrice()).thenReturn(100f);
        burger.setBuns(bun);
        assertEquals(200f, burger.getPrice(), 0.001f);
    }

    @Test
    @DisplayName("getReceipt формирует корректный чек")
    @Description("Ожидаемая строка собирается через %n, чтобы тест не зависел от ОС")
    public void getReceiptContainsAllParts() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100f);
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getPrice()).thenReturn(50f);
        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("cutlet");
        when(filling.getPrice()).thenReturn(25f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String expected = String.format("(==== black bun ====)%n")
                + String.format("= sauce hot sauce =%n")
                + String.format("= filling cutlet =%n")
                + String.format("(==== black bun ====)%n")
                + String.format("%nPrice: %f%n", 275f);

        assertEquals(expected, burger.getReceipt());
    }
}