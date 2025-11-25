package com.jonathank.mycapacitorplugin;

import com.getcapacitor.Logger;

public class MyCapacitorPlugin {

    public String echo(String value) {
        Logger.info("Echo", value);
        return value;
    }
}
