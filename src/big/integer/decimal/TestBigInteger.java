package big.integer.decimal;

import java.math.BigInteger;

public class TestBigInteger {
    public static void main(String[] args) {
        int a=10;
        int b=30;
        BigInteger bigInteger1 = BigInteger.valueOf(30);

        System.out.println(bigInteger1);
        BigInteger bigInteger2 = BigInteger.valueOf(345678976);
        System.out.println(bigInteger2);
        BigInteger bigInteger3 = new BigInteger("2356741646545664894931261651513165416651031364351301346586");
        bigInteger3.add(bigInteger3);
        System.out.println(bigInteger3);

        BigInteger D = BigInteger.TWO;
        System.out.println(D);


    }
}
