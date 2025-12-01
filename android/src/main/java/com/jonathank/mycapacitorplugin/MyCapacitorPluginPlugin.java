package com.jonathank.mycapacitorplugin;
import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.core.app.ActivityCompat;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.PermissionState;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.getcapacitor.annotation.PermissionCallback;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;

@CapacitorPlugin(name = "MyCapacitorPlugin", permissions = {
    @Permission(strings = { Manifest.permission.ACCESS_FINE_LOCATION }, alias = "location")
})
public class MyCapacitorPluginPlugin extends Plugin {

    private MyCapacitorPlugin implementation;
    private FusedLocationProviderClient fusedLocationClient;
    private LocationCallback locationCallback;
    private Handler timeoutHandler;
    private Runnable timeoutRunnable;

    private MyCapacitorPlugin getImplementation() {
        if (implementation == null) {
            implementation = new MyCapacitorPlugin();
        }
        return implementation;
    }

    private FusedLocationProviderClient getFusedLocationClient() {
        if (fusedLocationClient == null) {
            fusedLocationClient = LocationServices.getFusedLocationProviderClient(getContext());
        }
        return fusedLocationClient;
    }

    @PluginMethod()
    public void getCurrentPosition(PluginCall call) {
        if (getPermissionState("location") != PermissionState.GRANTED) {
            requestPermissionForAlias("location", call, "locationPermsCallback");
            return;
        }
        fetchLocation(call);
    }

    @PermissionCallback
    private void locationPermsCallback(PluginCall call) {
        if (getPermissionState("location") == PermissionState.GRANTED) {
            fetchLocation(call);
        } else {
            call.reject("Location permissions denied.");
        }
    }

     private void fetchLocation(PluginCall call) {
        new Thread(() -> {
            if (ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                call.reject("Location permissions not granted.");
                return;
            }

            getFusedLocationClient().getLastLocation()
                .addOnSuccessListener(location -> {
                    if (location != null) {
                        sendLocationResult(call, location);
                    } else {
                        // If last location is null, request new location updates
                        requestLocationUpdates(call);
                    }
                })
                .addOnFailureListener(e -> {
                    call.reject("Failed to get last location: " + e.getMessage());
                });
        }).start();
    }

    private void requestLocationUpdates(PluginCall call) {
        LocationRequest locationRequest = new LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 10000)
                .setMinUpdateIntervalMillis(5000)
                .build();

        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(LocationResult locationResult) {
                if (timeoutHandler != null && timeoutRunnable != null) {
                    timeoutHandler.removeCallbacks(timeoutRunnable);
                }

                if (locationResult == null) {
                    return;
                }
                for (Location location : locationResult.getLocations()) {
                    sendLocationResult(call, location);
                    getFusedLocationClient().removeLocationUpdates(locationCallback); // Stop updates after first result
                    return;
                }
            }
        };

        if (ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            call.reject("Location permissions not granted for updates.");
            return;
        }
        getFusedLocationClient().requestLocationUpdates(locationRequest, locationCallback, Looper.getMainLooper());

        timeoutHandler = new Handler(Looper.getMainLooper());
        timeoutRunnable = () -> {
            getFusedLocationClient().removeLocationUpdates(locationCallback);
            call.reject("Location timeout.");
        };
        timeoutHandler.postDelayed(timeoutRunnable, 15000); // 15 seconds timeout
    }

    private void sendLocationResult(PluginCall call, Location location) {
        JSObject ret = new JSObject();
        ret.put("latitude", location.getLatitude());
        ret.put("longitude", location.getLongitude());
        Log.d("MyCapacitorPlugin", "Sending location: " + ret.toString());
        call.resolve(ret);
    }

    @PluginMethod
    public void echo(PluginCall call) {
        String value = call.getString("value");

        JSObject ret = new JSObject();
        ret.put("value", getImplementation().echo(value));
        call.resolve(ret);
    }
}
