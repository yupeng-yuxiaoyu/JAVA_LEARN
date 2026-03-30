import java.util.*;
import java.util.stream.*;

public class StreamPractice {
    public static void main(String[] args) {
        // 学生数据
        List<Student> students = List.of(
            new Student(1, "张三", "A班", 85),
            new Student(2, "李四", "B班", 62),
            new Student(3, "王五", "A班", 90),
            new Student(4, "赵六", "B班", 78),
            new Student(5, "钱七", "A班", 55),
            new Student(6, "孙八", "C班", 88)
        );

        System.out.println("=== 练习1：找出及格的学生姓名 ===");
        // TODO: 过滤分数 >= 60，提取姓名，收集为 List
        List<String> passedNames = students.stream()
            .filter(s -> s.getScore() >= 60)
            .map(Student::getName)
            .collect(Collectors.toList());
        System.out.println(passedNames);

        System.out.println("\n=== 练习2：按分数降序排列，取前3名 ===");
        // TODO: 按分数降序，取前3个学生
        List<Student> top3 = students.stream()
            .sorted(Comparator.comparingInt(Student::getScore).reversed())
            .limit(3)
            .collect(Collectors.toList());
        top3.forEach(System.out::println);

        System.out.println("\n=== 练习3：统计各班级人数 ===");
        // TODO: 按班级分组，统计人数
        Map<String, Long> countByClass = students.stream()
            .collect(Collectors.groupingBy(Student::getClassName, Collectors.counting()));
        System.out.println(countByClass);

        System.out.println("\n=== 练习4：学生列表转Map（学号→姓名）===");
        // TODO: 转成 Map<Integer, String>，key是学号，value是姓名
        Map<Integer, String> idToName = students.stream()
            .collect(Collectors.toMap(Student::getId, Student::getName));
        System.out.println(idToName);

        System.out.println("\n=== 练习5：是否有满分学生（分数=100）===");
        // TODO: 用 anyMatch 判断
        boolean hasPerfect = students.stream()
            .anyMatch(s -> s.getScore() == 100);
        System.out.println(hasPerfect ? "有满分学生" : "没有满分学生");
    }
}

class Student {
    private int id;
    private String name;
    private String className;
    private int score;

    public Student(int id, String name, String className, int score) {
        this.id = id;
        this.name = name;
        this.className = className;
        this.score = score;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getClassName() { return className; }
    public int getScore() { return score; }

    @Override
    public String toString() {
        return name + "(" + className + ", " + score + "分)";
    }
}