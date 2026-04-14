public class Q4_StudentPrint {
    static class Student {
        String name;
        int score;

        Student(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Student tom = new Student("Tom", 85);
        System.out.println("第4題：建立學生物件並印出姓名與分數");
        System.out.println(tom.name + ": " + tom.score);
    }
}
