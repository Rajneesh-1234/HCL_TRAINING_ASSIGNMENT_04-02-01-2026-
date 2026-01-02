package model;

public class Student {
    private int id;
    private String name;
    private String branch;
    private double percentage;
    private int yearOfPassing;
    private int semester;

    public Student() {
    }

    public Student(int id, String name, String branch, double percentage, int yearOfPassing, int semester) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.percentage = percentage;
        this.yearOfPassing = yearOfPassing;
        this.semester = semester;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public int getYearOfPassing() {
        return yearOfPassing;
    }

    public void setYearOfPassing(int yearOfPassing) {
        this.yearOfPassing = yearOfPassing;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", branch='" + branch + '\'' +
                ", percentage=" + percentage +
                ", yearOfPassing=" + yearOfPassing +
                ", semester=" + semester +
                '}';
    }
}
