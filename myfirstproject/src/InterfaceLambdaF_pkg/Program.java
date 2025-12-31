package InterfaceLambdaF_pkg;
public class Program {
    public static void main(String[] args) {

            StringProcessor vowels = (String str) -> {
                return str.replaceAll("[AEIOUaeiou]", "");
            };
            System.out.println(vowels.Processor("amit"));
        }


    }