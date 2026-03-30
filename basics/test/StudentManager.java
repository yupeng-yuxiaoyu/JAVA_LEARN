 import java.util.*;

public class StudentManager {
    // 使用 HashMap 存储，学号作为 key，O(1) 查找
    private Map<Integer, Student> students = new HashMap<>();

    // 1. 添加学生（学生不能重复）
    public void addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            throw new RuntimeException("学生已存在");
        }
        students.put(student.getId(), student);
    }

    // 2. 根据学号查找学生
    public Student findById(int id) {
        return students.get(id);
    }

    // 3. 获取所有学生（按学号排序）
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>(students.values());
        list.sort(Comparator.comparingInt(Student::getId));  // 按学号排序
        return list;
    }

    // 4. 统计某门课程的平均分
    public double getAverageScore(String course) {
        double sum = 0;
        int count = 0;

        for (Student student : students.values()) {
            Double score = student.getCourses().get(course);
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            throw new RuntimeException("没有学生选修这门课程");
        }
        return sum / count;
    }
}

  // 学生类
// id: 学号
// name: 姓名
// courses: 课程 Map<课程名, 分数>
class Student {
    private int id;
    private String name;
    private Map<String, Double> courses;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new HashMap<>();
    }

    // 添加课程成绩
    public void addCourse(String course, double score) {
        courses.put(course, score);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Double> getCourses() {
        return courses;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', courses=" + courses + "}";
    }
}