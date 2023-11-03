import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Inspector<T> {
    private Class<T> inspectedClass;


    public Inspector(){

    }
    public Inspector(Class<T> inspectedClass){
        this.inspectedClass = inspectedClass;
    }

    public T createInstance() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        return this.inspectedClass.getDeclaredConstructor().newInstance();
    }

    public void displayInformations(){
        System.out.println("Information of the \"" + this.inspectedClass.getTypeName() + " \"class:");
        Class<?> superclass = inspectedClass.getSuperclass();
        System.out.println("Superclass: " + superclass.getTypeName());
        Method[] methods = inspectedClass.getDeclaredMethods();
        System.out.println(methods.length + " methods:");

        for (Method method : methods) {
            System.out.println("- " + method.getName());
        }

        Field[] fields = inspectedClass.getDeclaredFields();
        System.out.println(fields.length + " fields:");
        for (Field field : fields){
            System.out.println("- " + field.getName());
        }
    }
}
