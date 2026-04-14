public class Q5_CurveStudent {
    static class Student {
        String name;
        int score;

        Student(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Student s = new Student("Tom", 55);
        int originalScore = s.score;
        System.out.println("第5題：低於 60 分則加 10 分");
        curve(s);
        System.out.println(s.name + " 原始成績: " + originalScore + ", 調整後成績: " + s.score);
    }

    public static void curve(Student s) {
        if (s.score < 60) {
            s.score += 10;
        }
    }
}
