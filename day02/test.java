import ex_04.Gecko;

public class test {

    public static void main(String[] args){
        Gecko gecko = new Gecko("Arthur",3);
        Gecko gecko1 = new Gecko();
        gecko.status();
        gecko1.status();
        System.out.println(gecko.getName());
        System.out.println(gecko1.getName());
    }

}
