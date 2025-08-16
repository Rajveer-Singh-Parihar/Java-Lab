// Alternate to Creating an Abstract class that has been created to impose guidlines.
// We can Say Alternate of Multiple inheritance.
// we can access the feature of object through interface.

class Device {
    private int wattage;

    // Constructor
    public Device() {
        this.wattage = 0; // Default value
    }

    // Setter method
    public void setWattage(int wattage) {
        this.wattage = wattage;
    }

    // Getter method
    public int getWattage() {
        return this.wattage;
    }
}

class Main {
    public static void main(String[] args) {
        // Create an array of Device objects
        Device[] devices = new Device[3];
        
        // Initialize each object in the array
        for (int j = 0; j < devices.length; j++) {
            devices[j] = new Device();
        }

        // Set wattages
        devices[0].setWattage(60);
        devices[1].setWattage(100);
        devices[2].setWattage(200);

        // Print wattages
        for (int j = 0; j < devices.length; j++) {
            System.out.println("Device " + j + " wattage: " + devices[j].getWattage());
        }
    }
}
