import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TestRunner {

    public void runTests(Class<?> clazz) {
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods){
            System.out.println(method);
            Test testAnnotation = method.getAnnotation(Test.class);
            if (testAnnotation.enabled()){
                System.out.println("Executing test: " + testAnnotation.name());
                try {
                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    method.invoke(instance);
                } catch (Exception e) {
                    System.out.println("Error executing test " + testAnnotation.name() + ": " + e.getCause().getMessage());
                }
            }
        }
    }
}


