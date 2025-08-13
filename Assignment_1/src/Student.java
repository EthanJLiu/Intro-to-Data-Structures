import java.util.ArrayList;

public class Student {
    private String name;
    private String studentId;
    private ArrayList<Integer> grades;

    public Student(String studentName, String id) {
        name = studentName;
        studentId = id;
        grades = new ArrayList<Integer>();
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public double getAverageGrade() {
        double sum = 0;
        for (int i = 0; i < grades.size(); i++) {
            sum += grades.get(i);
        }
        double avg = sum/grades.size();
        return avg;
    }
}
