
import java.util.ArrayList;
import java.util.Scanner;


public class ParcelTrackingSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Parcel> parcels = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        System.out.println("======================================");
        System.out.println("       PARCEL TRACKING SYSTEM");
        System.out.println("======================================");

        do {

            System.out.println("\n========= MAIN MENU =========");
            System.out.println("1. Book a Parcel");
            System.out.println("2. Track a Parcel");
            System.out.println("3. Update Parcel Status");
            System.out.println("4. View All Parcels");
            System.out.println("5. Cancel a Parcel");
            System.out.println("6. Exit");
            System.out.println("=============================");

            choice = readInt("Enter your choice: ", 1, 6);

            switch (choice) {

                case 1:
                    bookParcel();
                    break;

                case 2:
                    trackParcel();
                    break;

                case 3:
                    updateParcelStatus();
                    break;

                case 4:
                    viewAllParcels();
                    break;

                case 5:
                    cancelParcel();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using Parcel Tracking System!"
                    );
                    break;
            }

        } while (choice != 6);

        sc.close();
    }

    

    static int readInt(String message, int min, int max) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine().trim();

            try {

                int value = Integer.parseInt(input);

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println(
                    "Invalid choice! Enter a number between "
                    + min + " and " + max
                );

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid whole number!");
            }
        }
    }

    static double readWeight() {

        while (true) {

            System.out.print("Enter Parcel Weight (kg): ");
            String input = sc.nextLine().trim();

            try {

                double weight = Double.parseDouble(input);

                if (Double.isFinite(weight)
                        && weight >= 0.1 && weight <= 50) {

                    return weight;
                }

                System.out.println(
                    "Weight must be between 0.1 kg and 50 kg!"
                );

            } catch (NumberFormatException e) {

                System.out.println("Enter a valid numeric weight!");
            }
        }
    }

    static String readName(String message) {

        while (true) {

            System.out.print(message);
            String name = sc.nextLine().trim();

            if (name.matches("[A-Za-z][A-Za-z .'-]{1,49}")) {
                return name;
            }

            System.out.println(
                "Name must contain 2-50 characters and valid letters!"
            );
        }
    }

    static String readPhone(String message) {

        while (true) {

            System.out.print(message);
            String phone = sc.nextLine().trim();

            if (phone.matches("[0-9]{10}")) {
                return phone;
            }

            System.out.println(
                "Phone number must contain exactly 10 digits!"
            );
        }
    }

    static String readAddress(String message) {

        while (true) {

            System.out.print(message);
            String address = sc.nextLine().trim();

            if (!address.isEmpty() && address.length() <= 120) {
                return address;
            }

            System.out.println(
                "Address cannot be empty and must be within 120 characters!"
            );
        }
    }

    static String readTrackingId() {

        System.out.print("Enter Tracking ID: ");
        return sc.nextLine().trim();
    }

    

    static void bookParcel() {

        System.out.println("\n========== BOOK A PARCEL ==========");

        System.out.println("\n--- SENDER DETAILS ---");

        String senderName = readName("Enter Sender Name: ");
        String senderPhone = readPhone("Enter Sender Phone: ");
        String senderAddress = readAddress("Enter Sender Address: ");

        System.out.println("\n--- RECEIVER DETAILS ---");

        String receiverName = readName("Enter Receiver Name: ");
        String receiverPhone = readPhone("Enter Receiver Phone: ");
        String receiverAddress = readAddress("Enter Receiver Address: ");

        System.out.println("\n--- PARCEL DETAILS ---");

        double weight = readWeight();

        System.out.println("\nSelect Delivery Type:");
        System.out.println("1. Standard Delivery");
        System.out.println("2. Express Delivery");

        int deliveryChoice = readInt("Enter choice: ", 1, 2);

        DeliveryService service;

        if (deliveryChoice == 1) {
            service = new StandardDelivery();
        } else {
            service = new ExpressDelivery();
        }

        Sender sender = new Sender(
            senderName, senderPhone, senderAddress
        );

        Receiver receiver = new Receiver(
            receiverName, receiverPhone, receiverAddress
        );

        Parcel parcel = new Parcel(
            weight, sender, receiver, service
        );

        parcels.add(parcel);

        System.out.println("\n*** PARCEL BOOKED SUCCESSFULLY! ***");

        parcel.displayParcelDetails();
    }

   

    static Parcel findParcel(String id) {

        for (Parcel parcel : parcels) {

            if (parcel.getTrackingId().equalsIgnoreCase(id)) {
                return parcel;
            }
        }

        return null;
    }



static void trackParcel() {

    System.out.println("\n========== TRACK YOUR PARCEL ==========");

    String id = readTrackingId();

    Parcel parcel = findParcel(id);

    if (parcel == null) {
        System.out.println("Parcel not found! Check your Tracking ID.");
        return;
    }

    ParcelStatus current = parcel.getStatus();

    System.out.println("\nTracking ID: " + parcel.getTrackingId());

    System.out.println("\nCurrent Status: " + current);

    System.out.println("\n========== DELIVERY JOURNEY ==========");

    if (current == ParcelStatus.CANCELLED) {

        System.out.println("[CANCELLED] Parcel has been cancelled.");

        return;
    }

    ParcelStatus[] journey = {
        ParcelStatus.BOOKED,
        ParcelStatus.PICKED_UP,
        ParcelStatus.IN_TRANSIT,
        ParcelStatus.OUT_FOR_DELIVERY,
        ParcelStatus.DELIVERED
    };

    for (ParcelStatus stage : journey) {

        if (stage.ordinal() <= current.ordinal()) {
            System.out.println("[COMPLETED] " + stage);
        } else {
            System.out.println("[PENDING]   " + stage);
        }
    }

    System.out.println("======================================");
}


    
static void updateParcelStatus() {

    System.out.println("\n========== UPDATE PARCEL STATUS ==========");

    String id = readTrackingId();

    Parcel parcel = findParcel(id);

    if (parcel == null) {
        System.out.println("Parcel not found!");
        return;
    }

    ParcelStatus current = parcel.getStatus();

    System.out.println("\nCurrent Status: " + current);

    if (current == ParcelStatus.DELIVERED ||
        current == ParcelStatus.CANCELLED) {

        System.out.println("This parcel cannot be updated further.");
        return;
    }

    ParcelStatus nextStatus;

    switch (current) {

        case BOOKED:
            nextStatus = ParcelStatus.PICKED_UP;
            break;

        case PICKED_UP:
            nextStatus = ParcelStatus.IN_TRANSIT;
            break;

        case IN_TRANSIT:
            nextStatus = ParcelStatus.OUT_FOR_DELIVERY;
            break;

        case OUT_FOR_DELIVERY:
            nextStatus = ParcelStatus.DELIVERED;
            break;

        default:
            return;
    }

    System.out.println("\nNext available status: " + nextStatus);

    System.out.print("Confirm status update? (yes/no): ");
    String confirm = sc.nextLine().trim();

    if (confirm.equalsIgnoreCase("yes")) {

        parcel.setStatus(nextStatus);

        System.out.println("\nStatus updated successfully!");
        System.out.println("New Status: " + parcel.getStatus());

    } else {

        System.out.println("Status update cancelled.");
    }
}


static void viewAllParcels() {

    System.out.println("\n================ ALL PARCELS ================");

    if (parcels.isEmpty()) {
        System.out.println("No parcels have been booked yet.");
        return;
    }

    System.out.printf(
        "%-12s %-10s %-12s %-15s %-20s%n",
        "Tracking ID", "Weight", "Type",
        "Charge", "Status"
    );

    System.out.println(
        "--------------------------------------------------------------------------"
    );

    for (Parcel parcel : parcels) {

        System.out.printf(
            "%-12s %-10.2f %-12s Rs.%-12.2f %-20s%n",
            parcel.getTrackingId(),
            parcel.getWeight(),
            parcel.getDeliveryType(),
            parcel.getDeliveryCharge(),
            parcel.getStatus()
        );
    }

    System.out.println(
        "=========================================================================="
    );
}


 

    static void cancelParcel() {

        System.out.println("\n========== CANCEL PARCEL ==========");

        String id = readTrackingId();

        Parcel parcel = findParcel(id);

        if (parcel == null) {

            System.out.println("Parcel not found!");
            return;
        }

        if (parcel.getStatus() == ParcelStatus.DELIVERED
                || parcel.getStatus() == ParcelStatus.CANCELLED) {

            System.out.println(
                "This parcel cannot be cancelled!"
            );
            return;
        }

        parcel.setStatus(ParcelStatus.CANCELLED);

        System.out.println("Parcel cancelled successfully!");
    }
}



class Person {

    protected String name;
    protected String phone;
    protected String address;

    Person(String name, String phone, String address) {

        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Address: " + address);
    }
}



class Sender extends Person {

    Sender(String name, String phone, String address) {

        super(name, phone, address);
    }
}



class Receiver extends Person {

    Receiver(String name, String phone, String address) {

        super(name, phone, address);
    }
}



abstract class DeliveryService {

    abstract double calculateCharge(double weight);

    abstract String getDeliveryType();
}



class StandardDelivery extends DeliveryService {

    @Override
    double calculateCharge(double weight) {

        return Math.max(50, weight * 30);
    }

    @Override
    String getDeliveryType() {

        return "Standard";
    }
}



class ExpressDelivery extends DeliveryService {

    @Override
    double calculateCharge(double weight) {

        return Math.max(100, weight * 50);
    }

    @Override
    String getDeliveryType() {

        return "Express";
    }
}


enum ParcelStatus {

    BOOKED,
    PICKED_UP,
    IN_TRANSIT,
    OUT_FOR_DELIVERY,
    DELIVERED,
    CANCELLED
}


class Parcel {

    private static int idCounter = 1000;

    private String trackingId;
    private double weight;
    private double deliveryCharge;
    private ParcelStatus status;

    private Sender sender;
    private Receiver receiver;

    private DeliveryService deliveryService;

    Parcel(double weight, Sender sender,
           Receiver receiver, DeliveryService deliveryService) {

        idCounter++;

        this.trackingId = "PKG" + idCounter;
        this.weight = weight;
        this.sender = sender;
        this.receiver = receiver;
        this.deliveryService = deliveryService;

        this.deliveryCharge = deliveryService.calculateCharge(weight);

        this.status = ParcelStatus.BOOKED;
    }
    public String getDeliveryType() {
      return deliveryService.getDeliveryType();
    }
     public String getSenderName() {
     return sender.name;
    }
 
    public String getReceiverName() {
      return receiver.name;
    }


    public String getTrackingId() {
        return trackingId;
    }

    public double getWeight() {
        return weight;
    }

    public double getDeliveryCharge() {
        return deliveryCharge;
    }

    public ParcelStatus getStatus() {
        return status;
    }


    public void setStatus(ParcelStatus status) {
        this.status = status;
    }


    public void displayParcelDetails() {

        System.out.println("\n========== PARCEL DETAILS ==========");

        System.out.println("Tracking ID: " + trackingId);
        System.out.println("Weight: " + weight + " kg");

        System.out.println(
            "Delivery Type: " + deliveryService.getDeliveryType()
        );

        System.out.printf(
            "Delivery Charge: Rs. %.2f%n", deliveryCharge
        );

        System.out.println("Status: " + status);

        System.out.println("\n--- SENDER DETAILS ---");
        sender.displayDetails();

        System.out.println("\n--- RECEIVER DETAILS ---");
        receiver.displayDetails();

        System.out.println("====================================");
    }
}
