package Factory;

import java.util.ArrayList;
import java.util.List;

public class Factory {

    public Toy create(String string) throws NoSuchToyException {
        switch (string){
            case "teddy":
                return new TeddyBear();
            case "gameboy":
                return new Gameboy();
            default:
                throw new NoSuchToyException("No such toy: " + string + '.');
        }
    }

    public List<GiftPaper> getPapers(int number){
        List<GiftPaper> giftpapers = new ArrayList<>();
        for(int i = 0; i < number;i++){
            giftpapers.add(new GiftPaper());
        }

        return giftpapers;
    }
}