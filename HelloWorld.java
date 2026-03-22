public class HelloWorld {
    public static void main(String[] args) {
        var name = args.length > 0 ? args[0] : "World";
        System.out.println(String.format("Hello, %s!", name));
        // System.out.println("Hello, " + name + "!");
    }
}