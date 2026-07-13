//WAP to create a Room class, the attributes of this class are roomno, roomtype, roomarea and ACmachine.
// In this class the member functions are setData and displayData.
// Use member function to set data and display that data using displayData() method.
import java.util.Scanner;
class Room {
    private int roomno;
    private String roomtype;
    private double roomarea;
    
    private boolean ACmachine;
    public void setData(int roomno, String roomtype, double roomarea, boolean ACmachine) {
        this.roomno = roomno;
        this.roomtype = roomtype;
        this.roomarea = roomarea;
        this.ACmachine = ACmachine;
    }
    public void displayData() {
        System.out.println("Room Details:");
        System.out.println("Room Number : " + roomno);
        System.out.println("Room Type   : " + roomtype);
        System.out.println("Room Area   : " + roomarea + " sq.ft");
        System.out.println("AC Available: " + (ACmachine ? "Yes" : "No"));
    }
}
public class RoomClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Room r1 = new Room();
        System.out.print("Enter Room Number: ");
        int roomno = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Room Type (e.g. Single/Double): ");
        String roomtype = sc.nextLine();
        System.out.print("Enter Room Area (sq.ft): ");
        double roomarea = sc.nextDouble();
        System.out.print("Does room have AC? (true/false): ");
        boolean ACmachine = sc.nextBoolean();
        r1.setData(roomno, roomtype, roomarea, ACmachine);
        System.out.println("\n--- Room Information ---");
        r1.displayData();

        sc.close();
    }
}
