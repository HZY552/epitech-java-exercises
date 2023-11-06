public class Example {

    public static void main(String[] args){
        AppleSmoothie appleSmoothie = new AppleSmoothie();
        System.out.println(appleSmoothie.getPrice());
        System.out.println(appleSmoothie.getCalories());
        System.out.println(appleSmoothie.isaCan());

        Coke coke = new Coke();
        System.out.println(coke.getCalories());
        System.out.println(coke.getPrice());
        System.out.println(coke.isaCan());
    }

}
