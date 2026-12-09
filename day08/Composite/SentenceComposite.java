package Composite;

import java.util.ArrayList;
import java.util.List;

public class SentenceComposite implements Sentence{
    protected List<Sentence> childSentence = new ArrayList<>();

    public void add(Sentence sentence){
        this.childSentence.add(sentence);
    }

    public void remove(Sentence sentence){
        this.childSentence.remove(sentence);
    }

    @Override
    public void print() {
        for (Sentence sentence : childSentence) {
            sentence.print();
        }
    }
}
