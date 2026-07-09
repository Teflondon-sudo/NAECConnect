# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# signingConfig setting in build.gradle.kts.

# Retrofit
-keepattributes Signature
-keepattributes *Annotation*
-keep class retrofit2.** { *; }
-keep class sun.misc.Unsafe { *; }
-keep class com.google.errorprone.annotations.** { *; }

# kotlinx-serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.SerializationKt
-keep,includedescriptorclasses class com.naec.connect.**$$serializer { *; }
-keepclasseswithmembers class com.naec.connect.** {
    kotlinx.serialization.SerialName <methods>;
}

# Hilt
-keep class dagger.hilt.android.lifecycle.HiltViewModel
-keep class dagger.hilt.InstallIn

# Keep Compose runtime
-keep class androidx.compose.** { *; }
-keep interface androidx.compose.** { *; }

# General
-keepnames class * extends android.view.View
-keepclasseswithmembernames class * {
    native <methods>;
}
