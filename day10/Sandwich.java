import java.util.List;

public abstract class Sandwich implements Food{

    protected boolean vegetarian = false;
    protected List<String> ingredients;
    protected float price;
    protected int calories;

    Sandwich(float price,int calories,boolean vegetarian,List<String> ingredients){
        this.price = price;
        this.calories = calories;
        this.vegetarian = vegetarian;
        this.ingredients = ingredients;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public int getCalories() {
        return calories;
    }

    public float getPrice() {
        return price;
    }
}
