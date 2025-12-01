import Foundation
import Capacitor

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(MyCapacitorPluginPlugin)
public class MyCapacitorPluginPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "MyCapacitorPluginPlugin"
    public let jsName = "MyCapacitorPlugin"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "echo", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getCurrentPosition", returnType: CAPPluginReturnPromise)
    ]
    private let implementation = MyCapacitorPlugin()

    @objc func echo(_ call: CAPPluginCall) {
        let value = call.getString("value") ?? ""
        call.resolve([
            "value": implementation.echo(value)
        ])
    }
    
    @objc func getCurrentPosition(_ call: CAPPluginCall) {
        implementation.getCurrentLocation(call: call)
    }
}

