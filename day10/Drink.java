public abstract class Drink implements Food{
    protected boolean aCan = false;
    protected float price;
    protected int calories;

    Drink(float price,int calories,boolean aCan){
        this.price = price;
        this.calories = calories;
        this.aCan = aCan;
    }
    public boolean isaCan() {
        return aCan;
    }

    public float getPrice() {
        return price;
    }

    public int getCalories() {
        return calories;
    }
}
