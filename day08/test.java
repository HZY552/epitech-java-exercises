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
        Warrior albert = new BasicWarrior () ;
        System . out . println (" Albert has " + albert . getHp () + " health points .");
        albert = new Shield( albert ) ;
        System . out . println (" Albert has " + albert . getHp () + " health points .");
        Warrior georges = new KingWarrior () ;
        System . out . println (" Georges has " + georges . getHp () + " health points and can hit " +
                georges . getDmg () + " damages .") ;
        georges = new FireSword ( georges ) ;
        georges = new Shield ( georges ) ;
        System . out . println (" Georges has " + georges . getHp () + " health points .") ;
        System . out . println (" Georges can hit " + georges . getDmg () + " damages .") ;
    }


}
