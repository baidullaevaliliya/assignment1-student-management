public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Anel", "2609", "Computer Science");
        Student s2 = new Student("Aigerim", "2614", "Information Systems");
        Student s3 = new Student("Temirlan", "2605", "Data Science");
        Student s4 = new Student("Kamila", "2618", "Software Engineering");
        Student s5 = new Student("Erasyl", "2623", "Artificial Intelligence");

        s1.updateGPA(4.0);
        s1.addCredits(20);

        s2.updateGPA(3.15);
        s2.addCredits(35);

        s3.updateGPA(3.90);
        s3.addCredits(42);

        s4.updateGPA(2.85);
        s4.addCredits(28);

        s5.updateGPA(3.55);
        s5.addCredits(30);

        s1.updateGPA(5.0);     // invalid GPA
        s1.addCredits(-10);    // invalid credits

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        Course course = new Course("Object-Oriented Programming", "Aidynkyzy Aidana", 4);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s5, 3);
        course.addStudent(s4, 99);

        System.out.println("\n" + course);
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent());

        Student[] allStudents = {s1, s2, s3, s4, s5};
        System.out.println("\nTop GPA student: " + getTopStudent(allStudents));
        System.out.println("Honors count: " + countHonors(allStudents));
        System.out.println("Total credits: " + totalCredits(allStudents));
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }
}
