package chap_01;

public class _07_TypeCasting {
    static void main(String[] args) {
        //형변환
        //정수형에서 실수형으로
        //실수형에서 정수형으로

        //int score = 93 + 98.8; 정수 +실수로 인한 오류

        int score = 93;
        System.out.println(score);//93
        System.out.println((float)score);//93.0 괄호 앞에 변경
        System.out.println((double)score);//93.0

        float score_f = 93.3f;
        double score_d = 93.8;
        System.out.println((int)score_f); //93
        System.out.println((int)score_d); //93

        score = 93 + (int)98.8;// 결과값 93+98
        System.out.println(score);

        score_d = (double)93 + 98.8;
        System.out.println(score_d);

        //변수에 형변환된 데이터 집어넣기
        double convertedScoreDouble = score;

        int convertedScoreInt = (int)score_d;

        //숫자를 문자열로 형변환

        String s1 = String.valueOf(93); // s1문자열에 93의 값을 문자열로 입력
        s1 = Integer.toString(93);

        System.out.println(s1);

        String s2 = String.valueOf(98.8);

        s2 = Double.toString(98.8);
        System.out.println(s2);

        //문자열을 숫자로 형변환
        int i = Integer.parseInt("93");

        System.out.println(i);

        double d = Double.parseDouble("98.8");

        System.out.println(d);

        int error = Integer.parseInt("자바");




    }
}
