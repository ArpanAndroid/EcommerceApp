# ProGuard/R8 Rules for EcomApp
# These rules prevent optimization, shrinking, and obfuscation from breaking Ktor and Kotlinx Serialization.

# --- Kotlinx Serialization ---
# Keep the generated serializer companion classes and fields so JSON parsing doesn't break.
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod

# Keep serializable classes and their companion objects
-keepclassmembers class * {
    *** Companion;
}

# Keep the fields of classes annotated with @Serializable
-keepclasseswithmembers class * {
    @kotlinx.serialization.Serializable <fields>;
}

# Keep classes implementing KSerializer
-keep class * implements kotlinx.serialization.KSerializer {
    *;
}

# --- Ktor Client ---
# Keep Ktor classes and prevent warn messages about platform-specific networking engines
-keep class io.ktor.** { *; }
-dontwarn io.ktor.**

# --- OkHttp Engine (used by Ktor) ---
# OkHttp uses reflection and optional dependencies; prevent warning alerts on missing classes
-dontwarn okhttp3.internal.platform.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**

# --- Coroutines ---
# Keep coroutine debug info and stack trace recovery
-keepnames class kotlinx.coroutines.internal.DiagnosticCoroutineContextException
-keeptracker class kotlinx.coroutines.internal.ThreadSafeHeap
