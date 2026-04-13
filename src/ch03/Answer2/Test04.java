package ch03.Answer2;

public class Test04 {
    static void main() {

        for(int i=0;i<=10;i++) {
//            if(i%2==0) {
//                System.out.println(i+":"+"짝수");
//            } else {
//                System.out.println(i+":"+"홀수");
//            }
            String str = i%2==0 ? "짝수" : "홀수";
            System.out.println(i+":"+str);
        }
    }
}


