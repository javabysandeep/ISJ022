package _11_exception_handling;

public class Demo8 {
    public static void main(String[] args) {
        try {
            String str = "a";
            System.out.println(str.charAt(1));
            str = null;
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("npe catch");
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("bounds catch");
        } catch (Exception e) {
            System.out.println("generic catch");
        }
    }
}
