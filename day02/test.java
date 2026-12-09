import ex_08.Gecko;
import ex_08.Snake;

public class test {

    public static void main(String[] args){
        Gecko gecko = new Gecko("titi");
        Gecko gecko1 = new Gecko("ss");
        Snake snake = new Snake("hello");

        gecko.setEnergy(50);
        gecko1.setEnergy(50);
        System.out.println(gecko.getEnergy());
        System.out.println(gecko1.getEnergy());

        gecko.fraternize(gecko1);

        System.out.println(gecko.getEnergy());
        System.out.println(gecko1.getEnergy());
    }

}
