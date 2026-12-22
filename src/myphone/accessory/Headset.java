package myphone.accessory;

public class Headset {
    private String name;
    private boolean connected;

    public Headset(String name) {
        this.name = name;
        this.connected = false;
    }

    public String getName() {
        return name;
    }

    public void connect() {
        connected = true;
        System.out.println(name + " connected.");
    }

    public void disconnect() {
        connected = false;
        System.out.println(name + " disconnected.");
    }

    public boolean isConnected() {
        return connected;
    }
}
