package myphone.app.general;

public class App {
    protected String appName;
    protected String version;

    public App(String appName, String version) {
        this.appName = appName;
        this.version = version;
    }

    public String getAppName() {
        return appName;
    }

    public String getVersion() {
        return version;
    }

    public void run() {
        System.out.println(appName + " is running.");
    }
}
