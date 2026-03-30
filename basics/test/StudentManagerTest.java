import java.util.*;

public class StudentManagerTest {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        // 创建学生
        Student s1 = new Student(1001, "张三");
        s1.addCourse("数学", 85);
        s1.addCourse("英语", 90);

        Student s2 = new Student(1002, "李四");
        s2.addCourse("数学", 78);
        s2.addCourse("英语", 88);

        Student s3 = new Student(1003, "王五");
        s3.addCourse("数学", 92);
        s3.addCourse("物理", 80);

        // 添加学生
        manager.addStudent(s1);
        manager.addStudent(s2);
        manager.addStudent(s3);

        // 测试重复添加
        try {
            manager.addStudent(s1);
        } catch (RuntimeException e) {
            System.out.println("✅ 重复添加被拦截: " + e.getMessage());
        }

        // 查找学生
        System.out.println("\n查找学号 1002:");
        Student found = manager.findById(1002);
        System.out.println(found);

        // 获取所有学生（按学号排序）
        System.out.println("\n所有学生（按学号排序）:");
        for (Student s : manager.getAllStudents()) {
            System.out.println(s);
        }

        // 统计平均分
        System.out.println("\n数学平均分: " + manager.getAverageScore("数学"));
        System.out.println("英语平均分: " + manager.getAverageScore("英语"));

        // 测试不存在的课程
        try {
            manager.getAverageScore("化学");
        } catch (RuntimeException e) {
            System.out.println("✅ 课程不存在: " + e.getMessage());
        }
    }
}