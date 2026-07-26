package string.buffer;

import java.text.DecimalFormat;

public class DecimalFormatTest {
    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("0.0");
        System.out.println( df.format(23));

    }
}
