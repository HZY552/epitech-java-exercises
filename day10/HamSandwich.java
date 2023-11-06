import java.util.ArrayList;
import java.util.List;

public class HamSandwich extends Sandwich{
    protected ArrayList<String> list = new ArrayList<String>();
    HamSandwich() {
        super(4.00F, 230, false,createDefaultIngredients());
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

    @Override
    public List<String> getIngredients() {
        return super.getIngredients();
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
