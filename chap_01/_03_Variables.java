package chap_01;

public class _03_Variables {
    static void main(String[] args) {

        String name = "나도코딩";
        int hour = 15;
        double score = 90.5;
        char grade ='A';
        name = "이용욱";

        System.out.println(name + "님, 배송이 시작됩니다. "+hour+"시에 방문 예정입니다.");
        System.out.println(name + "님, 평균 점수는 " + score + " 입니다.");
        System.out.println("학점은 " + grade + " 입니다.");

        boolean pass = true;
        System.out.println("이번 시험에 합격 했을까요? " + pass);

        double d = 3.14123456789;
        float f = 3.14123456789f;

        System.out.println(d);
        System.out.println(f);

        long l = 1000000000000L;
        l = 1_000_000_000_000L;
        System.out.println(l);

    }

}


