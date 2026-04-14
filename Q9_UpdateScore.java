public class Q9_UpdateScore {
    static class Student {
        String name;
        int score;

        Student(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Student s = new Student("Tom", 85);
        System.out.println("第9題：更新學生分數");
        System.out.println("更新前: " + s.name + ": " + s.score);
        updateScore(s, 95);
        System.out.println("更新後: " + s.name + ": " + s.score);
    }

    public static void updateScore(Student s, int newScore) {
        s.score = newScore;
    }
}
