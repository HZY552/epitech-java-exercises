import java.util.HashMap;
import java.util.Map;

public class Stock {
    protected Map<Class<? extends Food>,Integer> stock = new HashMap<>();

    Stock(){
        stock.put(Bread.class,100);
        stock.put(FrenchBaguette.class,100);
        stock.put(SoftBread.class,100);
        stock.put(Drink.class,100);
        stock.put(AppleSmoothie.class,100);
        stock.put(Coke.class,100);
        stock.put(Sandwich.class,100);
        stock.put(HamSandwich.class,100);
        stock.put(Panini.class,100);
        stock.put(Dessert.class,100);
        stock.put(Cookie.class,100);
        stock.put(CheeseCake.class,100);
    }

    public int getNumberOf(Class<? extends Food> foodClass){
        return stock.getOrDefault(foodClass, 0);
    }

    public boolean add(Class<? extends Food> foodClass) throws NoSuchFoodException {
        if (!stock.containsKey(foodClass)) {
            throw new NoSuchFoodException("No such food type: " + foodClass.getName());
        }
        stock.put(foodClass, stock.get(foodClass) + 1);
        return true;
    }

    public boolean remove(Class<? extends Food> foodClass) throws NoSuchFoodException {
        if (!stock.containsKey(foodClass)) {
            throw new NoSuchFoodException("No such food type: " + foodClass.getName());
        }
        int currentStock = stock.get(foodClass);
        if (currentStock <= 0) {
            return false;
        }
        stock.put(foodClass, currentStock - 1);
        return true;
    }
}
