import Composite.SentenceComposite;
import Composite.Word;
import Factory.Factory;
import Factory.Toy;
import Factory.NoSuchToyException;
import Factory.GiftPaper;
import Factory.Elf;

import java.util.List;

public class test {

    public static void main(String[] args) throws NoSuchToyException {
        Word w1 = new Word (" word1 ") ;
        Word w2 = new Word (" word2 ") ;
        Word w3 = new Word (" word3 ") ;
        Word w4 = new Word (" word4 ") ;
        SentenceComposite sc1 = new SentenceComposite () ;
        SentenceComposite sc2 = new SentenceComposite () ;
        SentenceComposite sc3 = new SentenceComposite () ;
        sc1 . add ( w1 ) ;
        sc1 . add ( w2 ) ;
        sc1 . add ( w3 ) ;
        sc2 . add ( w4 ) ;
        sc3 . add ( sc2 ) ;
        sc3 . add ( sc1 ) ;
        sc3 . print () ;
    }


}
