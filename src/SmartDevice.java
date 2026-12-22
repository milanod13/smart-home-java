abstract class SmartDevice {
    private String device;
    private boolean isOn;
    
    public SmartDevice(String device){
        this.device = device;
        this.isOn = false; // it starts as off by default
    }

    public String getDevice() {
        return device;
    }

    public void turnOn() {
        isOn = true;
    }  

    public void turnOff() {
        isOn = false;
    }  

    public boolean isOn() {
        return isOn;
    }
    
    // A method that returns text (on/off) for a more user-friendly interface in the future
    public String getStatus() {
        if (isOn) {
            return "On";
        } else {
            return "Off";
        } 
    }

    // Each type of device shows its own info
    public abstract void showStatus();
}
