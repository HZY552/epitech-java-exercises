import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TestRunner {

    public void runTests(Class<?> clazz) {
        try{
            // Before Class
            for (Method method : clazz.getMethods()) {
                if (method.isAnnotationPresent(BeforeClass.class)) {
                    System.out.println("Before Class");
                    method.invoke(clazz.getDeclaredConstructor().newInstance());
                }
            }

            for (Method method : clazz.getMethods()) {
                // Before
                for (Method beforeMethod : clazz.getDeclaredMethods()) {
                    if (beforeMethod.isAnnotationPresent(Before.class)) {
                        System.out.println("Before");
                        beforeMethod.invoke(clazz.getDeclaredConstructor().newInstance());
                    }
                }
                // All Test
                if (method.isAnnotationPresent(Test.class)) {
                    Test testAnnotation = method.getAnnotation(Test.class);
                    if (testAnnotation.enabled()) {
                        System.out.println("Executing test: " + testAnnotation.name());
                        method.invoke(clazz.getDeclaredConstructor().newInstance());
                    }
                }
                // After
                for (Method afterMethod : clazz.getDeclaredMethods()) {
                    if (afterMethod.isAnnotationPresent(After.class)) {
                        System.out.println("After");
                        afterMethod.invoke(clazz.getDeclaredConstructor().newInstance());
                    }
                }
            }

            // After Class
            for (Method method : clazz.getDeclaredMethods()) {
                if (method.isAnnotationPresent(AfterClass.class)) {
                    System.out.println("After Class");
                    method.invoke(clazz.getDeclaredConstructor().newInstance());
                }
            }

        } catch (InvocationTargetException | IllegalAccessException | InstantiationException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
}


