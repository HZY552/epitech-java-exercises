package Factory;

public class GiftPaper {
    protected Toy gift;

    public void wrap(Toy set_toy){
        this.gift = set_toy;
    }

    public Toy unwrap(){
        Toy unwrappedToy = this.gift;
        this.gift = null;
        return unwrappedToy;
    }

}