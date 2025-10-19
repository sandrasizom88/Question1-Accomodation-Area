import java.util.Scanner;

public class SpokeApartmentsApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        AccommodationArea activeArea = null;
        GymArea gym = new GymArea();
        SwimmingPoolArea pool = new SwimmingPoolArea();

        while (true) {
            System.out.println("\n--- Spoke Apartments Menu ---");
            System.out.println("1 -> Select active area (G = Gym, P = Swimming)");
            System.out.println("2 -> Add occupants");
            System.out.println("3 -> Remove occupants");
            System.out.println("4 -> Switch ON a light (1-3)");
            System.out.println("5 -> Switch OFF a light (1-3)");
            System.out.println("6 -> View status of active area");
            System.out.println("7 -> View status of all areas");
            System.out.println("8 -> Quit");
            System.out.print("Enter option: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Select area (G = Gym, P = Swimming): ");
                    String area = input.nextLine().trim().toUpperCase();
                    if (area.equals("G")) activeArea = gym;
                    else if (area.equals("P")) activeArea = pool;
                    else System.out.println("Invalid area. Try again.");
                    break;

                case "2":
                    if (checkArea(activeArea)) {
                        System.out.print("Enter number of occupants to add: ");
                        int count = getValidInt(input);
                        System.out.print("Enter occupant name: ");
                        String name = input.nextLine().trim();
                        activeArea.addOccupants(count, name);
                    }
                    break;

                case "3":
                    if (checkArea(activeArea)) {
                        System.out.print("Enter number of occupants to remove: ");
                        int count = getValidInt(input);
                        System.out.print("Enter occupant name: ");
                        String name = input.nextLine().trim();
                        activeArea.removeOccupants(count, name);
                    }
                    break;

                case "4":
                    if (checkArea(activeArea)) {
                        System.out.print("Enter light number to switch ON (1-3): ");
                        int light = getValidLight(input);
                        activeArea.switchLightOn(light);
                    }
                    break;

                case "5":
                    if (checkArea(activeArea)) {
                        System.out.print("Enter light number to switch OFF (1-3): ");
                        int light = getValidLight(input);
                        activeArea.switchLightOff(light);
                    }
                    break;

                case "6":
                    if (checkArea(activeArea)) activeArea.viewStatus();
                    break;

                case "7":
                    System.out.println("\n--- All Areas Status ---");
                    gym.viewStatus();
                    pool.viewStatus();
                    break;

                case "8":
                    System.out.println("Exiting program...");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    public static boolean checkArea(AccommodationArea area) {
        if (area == null) {
            System.out.println("Select an area first (Option 1).");
            return false;
        }
        return true;
    }

    public static int getValidInt(Scanner input) {
        while (true) {
            try {
                int val = Integer.parseInt(input.nextLine().trim());
                if (val >= 0) return val;
                else System.out.print("Number must be non-negative. Try again: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a valid integer: ");
            }
        }
    }

    public static int getValidLight(Scanner input) {
        while (true) {
            try {
                int light = Integer.parseInt(input.nextLine().trim());
                if (light >= 1 && light <= 3) return light;
                else System.out.print("Light must be 1, 2, or 3. Try again: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a valid light number: ");
            }
        }
    }
}
