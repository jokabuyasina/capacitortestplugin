// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapacitorExampleplugin",
    platforms: [.iOS(.v14)],
    products: [
        .library(
            name: "CapacitorExampleplugin",
            targets: ["MyCapacitorPluginPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor-swift-pm.git", from: "7.0.0")
    ],
    targets: [
        .target(
            name: "MyCapacitorPluginPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-swift-pm"),
                .product(name: "Cordova", package: "capacitor-swift-pm")
            ],
            path: "ios/Sources/MyCapacitorPluginPlugin"),
        .testTarget(
            name: "MyCapacitorPluginPluginTests",
            dependencies: ["MyCapacitorPluginPlugin"],
            path: "ios/Tests/MyCapacitorPluginPluginTests")
    ]
)