import Factory.Factory;
import Factory.Toy;
import Factory.NoSuchToyException;
import Factory.GiftPaper;

import java.util.List;

public class test {

    public static void main(String[] args) throws NoSuchToyException {
        Factory factory = new Factory();
        Toy res = factory.create("Gameboy");
        System.out.println(res);
        List<GiftPaper> giftPapers = factory.getPapers(5);
        System.out.println(giftPapers);
    }


}
