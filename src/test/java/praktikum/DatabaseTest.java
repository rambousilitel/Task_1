package praktikum;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class DatabaseTest {

    @Test
    public void databaseConstructorFillsBunsAndIngredients() {
        Database database = new Database();

        List<Bun> buns = database.availableBuns();
        List<Ingredient> ingredients = database.availableIngredients();

        assertNotNull(buns);
        assertNotNull(ingredients);

        // в конструкторе 3 булки и 6 ингредиентов
        assertEquals(3, buns.size());
        assertEquals(6, ingredients.size());
    }

    @Test
    public void availableBunsReturnsSameListEveryTime() {
        Database database = new Database();

        List<Bun> firstCall = database.availableBuns();
        List<Bun> secondCall = database.availableBuns();

        assertSame(firstCall, secondCall);
    }

    @Test
    public void availableIngredientsReturnsSameListEveryTime() {
        Database database = new Database();

        List<Ingredient> firstCall = database.availableIngredients();
        List<Ingredient> secondCall = database.availableIngredients();

        assertSame(firstCall, secondCall);
    }
}
