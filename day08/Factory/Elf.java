package Factory;

import java.util.List;

public class Elf {
    protected Toy toy;
    protected List<GiftPaper> papers;
    protected Factory factory;

    public Elf(Factory set_factory){
        this.factory = set_factory;
    }

    public boolean pickToy(String str){
        if (this.toy != null){
            System.out.println("Minute please?! I'm not that fast.");
            return false;
        }

        try {
            this.toy = this.factory.create(str);
            System.out.println("What a nice one! I would have liked to keep it...");
            return true;
        }catch (NoSuchToyException e) {
            System.out.println("I didn't find any " + str + ".");
            return false;
        }

    }

    public boolean pickPapers(int number){
        this.papers = this.factory.getPapers(number);
        return true;
    }

    public GiftPaper pack(){
        GiftPaper giftPaper = new GiftPaper();
        if (this.toy != null && this.papers != null && !this.papers.isEmpty()){
            giftPaper.wrap(this.toy);
            this.papers.remove(0);
            System.out.println("And another kid will be happy!");
        } else if (this.papers == null || this.papers.isEmpty()) {
            System.out.println("Wait... I can't pack it with my shirt.");
            return null;
        } else {
            System.out.println("I don't have any toy, but hey at least it's paper!");
        }

        return giftPaper;
    }
}