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
        return false;
    }

    public boolean pickPapers(int number){
        return false;
    }

    public GiftPaper pack(){
        return papers.get(0);
    }
}