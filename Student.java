public class Student {
    private final int id;
    private String name;
    private double mathGrade, scienceGrade;
    private static int studentCount = 0;

    // awel constructor bynady el tany b 0.0 ll drgat
    public Student(int id, String name) {
        this(id, name, 0.0, 0.0);
    }

    // el constructor el tany by7ot el data w yzwed el count marra wa7da
    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    // setters b validation mn 0 l 100
    public void setMathGrade(double mathGrade) {
        if(mathGrade >= 0 && mathGrade <= 100) {
            this.mathGrade = mathGrade;
        } else {
            System.out.println("Invalid math grade. Keeping previous grade.");
        }
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade >= 0 && scienceGrade <= 100) {
            this.scienceGrade = scienceGrade;
        } else {
            System.out.println("Invalid science grade. Keeping previous grade.");
        }
    }

    public double getAverage() {
        return (mathGrade + scienceGrade) / 2.0;
    }

    // nage7 lw el avg 60 aw akbar
    public String getStatus() {
        if(getAverage() >= 60) return "Pass";
        else return "Fail";
    }

    // bntba3 byanat el taleb kolha
    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Math: " + mathGrade + " | Science: " + scienceGrade + " | Average: " + getAverage() + " | Status: " + getStatus());
    }
}
