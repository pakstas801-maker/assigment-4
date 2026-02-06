public class Course {
    private String courseName;
    private String day;
    private String time;

    public Course(String courseName, String day, String time) {
        this.courseName = courseName;
        this.day = day;
        this.time = time;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDay() {
        return day;
    }

    public String getTime() {
        return time;
    }
}
