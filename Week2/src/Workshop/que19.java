package Workshop;
public class que19 {
    public static void main(String[] Args) {
        double[] floatingNums = { 2.9, 6.7, 6.9, 5.1 };
        double avg = 0, sum = 0;
        for (int i = 0; i < floatingNums.length; i++) {
            sum += floatingNums[i];
        }
        System.out.println("Sum is: " + sum);
        System.out.println("Average is: " + sum / floatingNums.length);
    }
}
