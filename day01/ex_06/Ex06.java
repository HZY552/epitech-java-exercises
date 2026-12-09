
public class Ex06 {

    public static void sequence(int n){
        if (n < 0) {
            return;
        }

        String nbrSequence = "1";

        if (n == 0){
            System.out.println(nbrSequence);
        }else{
            for (int i = 1; i <= n + 1; i++) {
                System.out.println(nbrSequence);
                nbrSequence = getNextitem(nbrSequence);
            }
        }
    }

    public static String getNextitem(String current) {
        StringBuilder next = new StringBuilder();
        char Char = current.charAt(0);
        int c = 1;

        for (int i = 1; i < current.length(); i++) {
            if (current.charAt(i) == Char) {
                c++;
            } else {
                next.append(c).append(Char);
                Char = current.charAt(i);
                c = 1;
            }
        }

        next.append(c).append(Char);
        return next.toString();
    }
}
