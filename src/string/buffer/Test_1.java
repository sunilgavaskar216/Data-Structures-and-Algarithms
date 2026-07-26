package string.buffer;

public class Test_1 {

    public static void main(String[] args) {
        StringBuffer sb =new StringBuffer();
        StringBuffer sb2 = new StringBuffer("sunil gavaskar");
        StringBuffer sb3 = new StringBuffer(30);
        sb2.replace(1,3,"WW");
//        System.out.println(sb);
        System.out.println(sb2);
        sb2.delete(1,3);
        System.out.println(sb2);
//        System.out.println(sb3.append("sb3sb3sb3sb3sb3sb3sb3sb3sb3sb3sb3sb3sb3sb3sb3");
//        System.out.println(sb3.length());

    }
}
