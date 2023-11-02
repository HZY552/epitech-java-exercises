import Factory.Factory;
import Factory.Toy;
import Factory.NoSuchToyException;
import Factory.GiftPaper;
import Factory.Elf;

import java.util.List;

public class test {

    public static void main(String[] args) throws NoSuchToyException {
        Factory factory = new Factory();
        Elf elf = new Elf(factory);
        elf.pickPapers(5);
        elf.pickToy("teddy");
        System.out.println(elf.pack());
    }


}
