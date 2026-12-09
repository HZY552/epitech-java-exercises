public abstract class Menu <T extends Food,U extends Food> implements Food{
    protected T drink;
    protected U meal;

    public Menu(T drink, U meal) {
        this.drink = drink;
        this.meal = meal;
    }

    public T getDrink() {
        return drink;
    }

    public U getMeal() {
        return meal;
    }

    @Override
    public float getPrice() {
        return 0.9F * (drink.getPrice() + meal.getPrice());
    }

    @Override
    public int getCalories(){
        return drink.getCalories() + meal.getCalories();
    }
}
