import java.util.ArrayList;
import java.util.List;

public class Panini extends Sandwich{
    Panini() {
        super(3.50F, 120, true, createDefaultIngredients());
    }

    @Override
    public List<String> getIngredients() {
        return super.getIngredients();
    }

    @Override
    public float getPrice() {
        return super.getPrice();
    }

    @Override
    public int getCalories() {
        return super.getCalories();
    }

    @Override
    public boolean isVegetarian() {
        return super.isVegetarian();
    }

    public static List<String> createDefaultIngredients(){
        List<String> list = new ArrayList<String>();
        list.add("tomato");
        list.add("salad");
        list.add("cucumber");
        list.add("avocado");
        list.add("cheese");

        return list;
    }
}
