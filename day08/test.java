import Composite.SentenceComposite;
import Composite.Word;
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
        Order order = new Order () ;
        Customer customer = new Customer () ;
        order . addObserver ( customer ) ;
        order . setData ("123.5326,237.9277", "6W 40 th Street, New York", 10) ;
        order . notifyObservers () ;
    }


}
