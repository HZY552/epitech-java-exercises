import java.util.List;

public abstract class Sandwich implements Food{

    protected boolean vegetarian = false;
    protected List<String> ingredients;

    public List<String> getIngredients() {
        return ingredients;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }
}
