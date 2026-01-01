package DAY1;
public class TotalAndAvgMarks {
    public static void main(String[] args) {
        if(args.length!=4) {
            System.out.println("Usage: java TotalAndAvgMarks <name> <marks1> <marks2> <marks3>");
            return;
        }
        String name = args[0];
        int mark1 = Integer.parseInt(args[1]);
        int mark2 = Integer.parseInt(args[2]);
        int mark3 = Integer.parseInt(args[3]);
        int total = mark1 + mark2 + mark3;
        int avg = total/3;

        System.out.println("Name: " + name);
        System.out.println("Marks in 3 subjects: " + mark1 + ", " + mark2 + ", " + mark3);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: "+avg);
    }
}
