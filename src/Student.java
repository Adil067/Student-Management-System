public class Student {
        private int id;
        private String name;
        private String rollNumber;
        private double marks;
        private String grade;

        // Constructor
        public Student(String name, String rollNumber, double marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks;
            this.grade = calculateGrade(marks);
        }

        private String calculateGrade(double marks) {
            if (marks >= 90) return "A+";
            else if (marks >= 75) return "A";
            else if (marks >= 60) return "B";
            else if (marks >= 45) return "C";
            else return "F";
        }

        // Getters
        public int getId() { return id; }
        public String getName() { return name; }
        public String getRollNumber() { return rollNumber; }
        public double getMarks() { return marks; }
        public String getGrade() { return grade; }

        // Setters
        public void setId(int id) { this.id = id; }
        public void setName(String name) { this.name = name; }
        public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
        public void setMarks(double marks) { this.marks = marks; }
        public void setGrade(String grade) { this.grade = grade; }
    }