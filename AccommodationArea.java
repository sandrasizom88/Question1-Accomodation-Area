import java.util.ArrayList;

public abstract class AccommodationArea {
    protected String name;
    protected ArrayList<String> occupants = new ArrayList<>();
    protected boolean[] lights = new boolean[3]; // lights 1-3

    public AccommodationArea(String name) {
        this.name = name;
        for (int i = 0; i < lights.length; i++) {
            lights[i] = false;
        }
    }

    public void addOccupants(int count, String occupantName) {
        for (int i = 0; i < count; i++) {
            occupants.add(occupantName);
        }
    }

    public void removeOccupants(int count, String occupantName) {
        for (int i = 0; i < count; i++) {
            if (occupants.contains(occupantName)) {
                occupants.remove(occupantName);
            }
        }
    }

    public void switchLightOn(int lightNum) {
        lights[lightNum - 1] = true;
    }

    public void switchLightOff(int lightNum) {
        lights[lightNum - 1] = false;
    }

    public void viewStatus() {
        System.out.println("\n--- " + name + " Status ---");
        System.out.println("Occupants (" + occupants.size() + "): " + occupants);
        for (int i = 0; i < lights.length; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
    }
}
