import java.util.*;

    public class reportcard {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter the Name:");
            String Name = sc.nextLine();

            System.out.println("Enter Your RollNo:");
            int Rollno = sc.nextInt();

            System.out.println("No. of Subjects:");
            int n = sc.nextInt();
            sc.nextLine();

            String[] subjects = new String[n];
            int[] marks = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.println("Enter the Subject " + (i + 1) + ":");
                subjects[i] = sc.nextLine();
            }

            for (int i = 0; i < n; i++) {
                System.out.println("Enter the marks of " + subjects[i] + ":");
                marks[i] = sc.nextInt();
            }

            System.out.println("\nSubjects and Marks:");
            for (int i = 0; i < n; i++) {
                System.out.println(subjects[i] + " : " + marks[i]);
            }

            result cal = new result();
            int total = cal.total(marks);
            double percentage = cal.percentage(marks);
            String Grade = cal.grade(marks);

            System.out.println("\nTotal Marks: " + total);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + Grade);

            sc.close();
        }
    }

    class result {
        public int total(int[] marks) {
            int total = 0;
            for (int i = 0; i < marks.length; i++) {
                total += marks[i];
            }
            return total;
        }

        public double percentage(int[] marks) {
            return (double) total(marks) / (marks.length * 100) * 100;
        }

        public String grade(int[] marks) {
            double percentage = percentage(marks);
            if (percentage >= 90) return "O";
            else if (percentage >= 80) return "A+";
            else if (percentage >= 70) return "A";
            else if (percentage >= 60) return "B";
            else if (percentage >= 50) return "C";
            else return "Fail";
        }
    }


