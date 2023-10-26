public class Cat extends Animal{
    private String name;
    private String color;
    public Cat(String name,String color){
        super(name,4,Type.MAMMAL);
        this.name = name;
        this.color = color;
        System.out.println(name + " : MEEEOOWWWW.");
    }

    public String getName(){
        return name;
    }

    public void meow(){
        System.out.println(this.getName() + " the " + color + " kitty is meowing.");
    }
}
