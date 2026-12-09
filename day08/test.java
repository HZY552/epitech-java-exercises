import Composite.SentenceComposite;
import Composite.Word;
import Decorator.*;
import Factory.Factory;
import Factory.Toy;
import Factory.NoSuchToyException;
import Factory.GiftPaper;
import Factory.Elf;
import Observer.Order;
import Observer.Customer;

import java.util.List;

public class test {

    public static void main(String[] args) throws NoSuchToyException {
        Factory factory = new Factory();

        Toy teddy = factory.create("teddy");
        Elf elf = new Elf(factory);
        elf.pickToy("teddy");
        elf.pack();


    }


}
