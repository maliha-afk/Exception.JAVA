public class Exp {
    public static void main(String[] args) {
        try {
            System.out.println(1/0);
            System.out.println(("No error inside try block"));
        }catch (Exception e){
            System.out.println("error inside try block " + e);
        }finally{
            System.out.println("finally block executed");
        }
}}
