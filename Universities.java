abstract class Course {
    protected String courseCode;// attributes making
    protected int credits;

    public Course(String courseCode, int credits)        //method declaring
    {
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public abstract void calculateWorkload();
}

class TheoryCourse extends Course {
    public TheoryCourse(String courseCode, int credits) {
        super(courseCode, credits);
    }


    public void calculateWorkload() {
        System.out.println("Workload for " + courseCode + " (Theory): " + (credits * 15) + " hours");
    }
}

class LabCourse extends Course {
    public LabCourse(String courseCode, int credits) {
        super(courseCode, credits);
    }


    public void calculateWorkload() {
        System.out.println("Workload for " + courseCode + " (Lab): " + (credits * 30) + " hours");
    }
}

public class Universities {
    public static void main(String[] args) {
        Course theory = new TheoryCourse("CS101", 3);
        Course lab = new LabCourse("BIO201", 4);

        theory.calculateWorkload();
        lab.calculateWorkload();
    }
}
