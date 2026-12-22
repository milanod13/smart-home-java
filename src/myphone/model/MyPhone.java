package myphone.model;

import java.util.ArrayList;
import myphone.accessory.Headset;
import myphone.app.general.App;

public class MyPhone {
    private String brand;
    private String model;
    private int storageCapacity;
    private final Battery battery;

    private ArrayList<App> apps;
    private Headset headset;

    private static int phoneCount = 0;

    public MyPhone(String brand, String model,
                   int storageCapacity, int batteryLevel) {
        this.brand = brand;
        this.model = model;
        this.storageCapacity = storageCapacity;
        this.battery = new Battery(batteryLevel);

        apps = new ArrayList<>();
        headset = null;

        phoneCount++;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    public void installApp(App app) {
        if (app != null) {
            apps.add(app);
        }
    }

    // MyPhone only knows the general App type. This allows it to start ANY app (including SmartHomeApp)
    // without knowing its internal details.
    public void startApp(App app) {
        if (apps.contains(app)) {
            app.run();
        } else {
            System.out.println("This app is not installed on the phone.");
        }
    }

    public void listApps() {
        System.out.println("Installed apps:");

        if (apps.isEmpty()) {
            System.out.println("No apps installed.");
            return;
        }

        for (App app : apps) {
            System.out.println(
                    app.getAppName() + " (version "
                    + app.getVersion() + ")"
            );
        }
    }

    public void attachHeadset(Headset headset) {
        this.headset = headset;
    }

    public Headset detachHeadset() {
        Headset detached = this.headset;
        this.headset = null;
        return detached;
    }

    public boolean hasHeadset() {
        return headset != null;
    }

    public void displayInfo() {
        System.out.println("Phone: " + brand + " " + model);
        System.out.println("Storage: " + storageCapacity + " GB");
        System.out.println("Battery: " + battery.getLevel() + "%");
    }

    public static int getPhoneCount() {
        return phoneCount;
    }
}
