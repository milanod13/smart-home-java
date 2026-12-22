package myphone;

import myphone.accessory.Headset;
import myphone.app.CallApp;
import myphone.app.FacebookApp;
import myphone.model.MyPhone;

public class MyPhoneDemo {
    public static void main(String[] args) {
        MyPhone phone1 = new MyPhone(
                "Apple", "iPhone 14", 256, 80
        );
        MyPhone phone2 = new MyPhone(
                "Samsung", "Galaxy S24", 256, 90
        );

        phone1.displayInfo();
        System.out.println();
        phone2.displayInfo();

        System.out.println();

        FacebookApp facebook = new FacebookApp("1.0");
        phone1.installApp(facebook);
        facebook.run();
        facebook.use(phone1);

        System.out.println();

        CallApp callApp = new CallApp("1.0");
        phone1.installApp(callApp);
        callApp.run();
        callApp.makeCall("12345678", 4);
        callApp.makeCall("87654321", 7);
        callApp.printCallHistory();

        System.out.println();
        phone1.listApps();

        System.out.println();

        Headset sony = new Headset("Sony WH-1000XM4");
        phone1.attachHeadset(sony);
        Headset moved = phone1.detachHeadset();
        phone2.attachHeadset(moved);

        System.out.println(
                "Phone 1 has headset: " + phone1.hasHeadset()
        );
        System.out.println(
                "Phone 2 has headset: " + phone2.hasHeadset()
        );

        System.out.println();
        System.out.println("Phones: " + MyPhone.getPhoneCount());
    }
}
