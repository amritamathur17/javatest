public class Main {

    public static void main(String[] args) {

        String source = "too long";
        char[] dest = new char[5];
        int trigger = 5;

        if (trigger == 5) {

            char[] srcArray = source.toCharArray();

            System.arraycopy(
                srcArray,
                0,
                dest,
                0,
                Math.min(srcArray.length, dest.length)
            );

            System.out.println(dest);
        }
    }
}
