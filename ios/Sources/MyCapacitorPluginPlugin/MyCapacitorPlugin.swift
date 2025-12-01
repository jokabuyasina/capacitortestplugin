import Foundation
import CoreLocation
import Capacitor

@objc public class MyCapacitorPlugin: NSObject, CLLocationManagerDelegate {
    private var locationManager: CLLocationManager?
    private var pluginCall: CAPPluginCall?

    @objc public func echo(_ value: String) -> String {
        print(value)
        return value
    }
    
    @objc public func getCurrentLocation(call: CAPPluginCall) {
        self.pluginCall = call
        DispatchQueue.main.async {
            self.locationManager = CLLocationManager()
            self.locationManager?.delegate = self
            
            // Check for location services authorization
            if CLLocationManager.authorizationStatus() == .notDetermined {
                self.locationManager?.requestWhenInUseAuthorization()
            } else if CLLocationManager.authorizationStatus() == .authorizedWhenInUse || CLLocationManager.authorizationStatus() == .authorizedAlways {
                self.locationManager?.requestLocation()
            } else {
                call.reject("Location services are not authorized.")
            }
        }
    }

    public func locationManager(_ manager: CLLocationManager, didUpdateLocations locations: [CLLocation]) {
        guard let location = locations.first else {
            pluginCall?.reject("Failed to get location.")
            return
        }
        
        var ret = JSObject()
        ret["latitude"] = location.coordinate.latitude
        ret["longitude"] = location.coordinate.longitude
        
        pluginCall?.resolve(ret)
        self.locationManager = nil // release the manager
    }

    public func locationManager(_ manager: CLLocationManager, didFailWithError error: Error) {
        pluginCall?.reject("Location manager failed: \(error.localizedDescription)")
        self.locationManager = nil // release the manager
    }
    
    public func locationManager(_ manager: CLLocationManager, didChangeAuthorization status: CLAuthorizationStatus) {
        if status == .authorizedWhenInUse || status == .authorizedAlways {
            locationManager?.requestLocation()
        } else if status == .denied || status == .restricted {
            pluginCall?.reject("User denied location permission.")
            self.locationManager = nil
        }
    }
}

