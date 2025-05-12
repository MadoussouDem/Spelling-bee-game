package graphicsExample;
public class Hello {
    public String hello () {
        return "hello";
    }
    public static void main(String[] args) throws Exception {
        System.out.println(new Hello().hello());
    }
}
