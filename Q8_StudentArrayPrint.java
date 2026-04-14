public class Q8_StudentArrayPrint {
    static class Student {
        String name;
        int score;

        Student(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student("Tom", 85),
                new Student("Amy", 92),
                new Student("Bob", 76)
        };

        System.out.println("第8題：印出三位學生姓名與分數");
        System.out.println("原始學生資料:");

        for (Student student : students) {
            System.out.println(student.name + ": " + student.score);
        }
    }
}
