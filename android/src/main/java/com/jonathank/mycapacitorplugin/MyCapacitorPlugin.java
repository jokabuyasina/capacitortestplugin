package com.jonathank.mycapacitorplugin;

import com.getcapacitor.Logger;
import java.util.ArrayList;
import java.util.List;

public class MyCapacitorPlugin {

    public String echo(String value) {
        Logger.info("Echo", value);
        return value;
    }

    public List<Object> getUserContact(int options) {
        Logger.info("getUserContact", "options: " + options);
        List<Object> contacts = new ArrayList<>();
        // Add your contact data retrieval logic here
        // This is where you fetch contacts from device or database
        return contacts;
    }

    public List<Object> getDeviceContacts(int options) {
        Logger.info("getDeviceContacts", "options: " + options);
        List<Object> deviceContacts = new ArrayList<>();
        // Add your device contact data retrieval logic here
        // This is where you fetch contacts from the device's contact list
        return deviceContacts;
    }

   



}
