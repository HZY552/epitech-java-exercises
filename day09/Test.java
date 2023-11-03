import java.lang.reflect.InvocationTargetException;

public class Test {


    public static void main(String[] args) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Inspector<Integer> inspector = new Inspector<Integer>(Integer.class);
        inspector.displayInformations();
        Inspector<Inspector> inspector1 = new Inspector<>(Inspector.class);
        System.out.println("Created instance: " + inspector1.createInstance());
    }
}
