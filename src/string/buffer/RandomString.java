package string.buffer;

import java.util.Random;


public class RandomString {
    static StringBuffer generateRandom(int size){
        StringBuffer sb = new StringBuffer(size);
        Random  random =  new Random();

        for(int i=0;i<size;i++){
            int randomNumber = 97+(int)(random.nextFloat()*26);
//            System.err.println(random.nextFloat());
//            System.out.println(random.nextFloat()*26);
            sb.append((char)randomNumber);
        }
        return sb;
    }

    public static void main(String[] args) {
        System.out.println(generateRandom(10));
    }

    }

