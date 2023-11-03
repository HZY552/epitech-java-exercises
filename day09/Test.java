public class Test {


    public static void main(String[] args){
        Inspector<Number> inspector = new Inspector<Number>(Number.class);
        inspector.displayInformations();

        Number numberInstance = inspector.createInstance();
        System.out.println("Created instance: " + numberInstance);

    }
}
