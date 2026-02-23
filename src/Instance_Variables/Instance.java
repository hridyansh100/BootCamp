package Instance_Variables;

public class Instance {
    int rollNum;
    String name;
    int totalMarks;
    int number = 10012; // if you wanted a default extra field

    public static void main(String[] args) {
    	Instance s = new Instance();
        s.rollNum = 1;
        s.name = "Alex";
        s.totalMarks = 450;

        System.out.println("Roll Number: " + s.rollNum);
        System.out.println("Name: " + s.name);
        System.out.println("Total Marks: " + s.totalMarks);
        System.out.println("Number: " + s.number);
    }
}