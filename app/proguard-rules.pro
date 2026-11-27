# Disable class renaming & cross-package repackaging so R8 never triggers
# IllegalAccessError on package-private kotlin.collections.* / androidx.* classes on Android 17 ART,
# while still keeping full R8 dead-code shrinking, Compose method inlining, and constant propagation.
-dontobfuscate

# Keep OSMDroid tile sources, overlays, reflection hooks, and SQLite writers intact
-keep class org.osmdroid.** { *; }
-dontwarn org.osmdroid.**

# Keep app domain models and AndroidX Startup initializers intact
-keep class com.reed.hagianggo.model.** { *; }
-keep class * extends androidx.startup.Initializer { *; }
