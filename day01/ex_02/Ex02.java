package ex_02;

public class Ex02 {

    public static String getAngryDog(int nbr){
        StringBuilder res = new StringBuilder();
        for (int i = 0;i<nbr;i++){
            res.append("woof");
        }

        return res.toString();
    }
}
