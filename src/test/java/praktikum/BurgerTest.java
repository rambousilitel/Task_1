package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun bun;

    @Mock
    private Ingredient ingredient1;

    @Mock
    private Ingredient ingredient2;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void getPriceReturnsCorrectSum() {
        when(bun.getPrice()).thenReturn(100f);
        when(ingredient1.getPrice()).thenReturn(50f);
        when(ingredient2.getPrice()).thenReturn(70f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        float expected = 100f * 2 + 50f + 70f;
        assertEquals(expected, burger.getPrice(), 0.0f);
    }

    @Test
    public void addIngredientIncreasesListSize() {
        burger.setBuns(new Bun("test bun", 100f));
        int before = burger.ingredients.size();

        burger.addIngredient(new Ingredient(IngredientType.FILLING, "cutlet", 50f));

        assertEquals(before + 1, burger.ingredients.size());
    }

    @Test
    public void removeIngredientDecreasesListSize() {
        burger.setBuns(new Bun("test bun", 100f));
        burger.addIngredient(new Ingredient(IngredientType.FILLING, "cutlet", 50f));
        burger.addIngredient(new Ingredient(IngredientType.SAUCE, "ketchup", 10f));

        int before = burger.ingredients.size();

        burger.removeIngredient(0);

        assertEquals(before - 1, burger.ingredients.size());
    }

    @Test
    public void moveIngredientChangesOrder() {
        burger.setBuns(new Bun("test bun", 100f));

        Ingredient first = new Ingredient(IngredientType.FILLING, "first", 10f);
        Ingredient second = new Ingredient(IngredientType.SAUCE, "second", 20f);

        burger.addIngredient(first);
        burger.addIngredient(second);

        burger.moveIngredient(0, 1);

        assertEquals(second, burger.ingredients.get(0));
        assertEquals(first, burger.ingredients.get(1));
    }

    @Test
    public void getReceiptContainsBunIngredientsAndPrice() {
        Bun realBun = new Bun("black bun", 100f);
        Ingredient sauce = new Ingredient(IngredientType.SAUCE, "chili", 20f);
        Ingredient filling = new Ingredient(IngredientType.FILLING, "cutlet", 50f);

        burger.setBuns(realBun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("black bun"));
        assertTrue(receipt.contains("chili"));
        assertTrue(receipt.contains("cutlet"));
        assertTrue(receipt.toLowerCase().contains("price"));
    }

}
