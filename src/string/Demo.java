package string;

public class Demo {
    public static void main(String[]args)
    {
        String demo="code crafter";
        String name=" riya ";
        System.out.println(demo.substring(5,12));
        System.out.println(demo.toUpperCase());
        System.out.println(demo.toLowerCase());
        System.out.println(name.trim());
        System.out.println(name);
        System.out.println(demo.equals(name));
        String first="java";
        String second="Java";
        System.out.println(first.equals(second));
        System.out.println(first.equalsIgnoreCase(second));
        System.out.println(second.contains("program"));
        System.out.println(first.replace('j','l'));
        System.out.println(second.replace("Java","Python"));



    }
}
