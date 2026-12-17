# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile
# ── AURA Lite: R8 is ON for release (upstream shipped unminified). ──────────
# Library consumer rules cover most of Hilt/Room/Compose; these cover the
# reflection/serialization surfaces this app itself relies on.
-keepattributes Signature, *Annotation*, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeInvisibleAnnotations
# kotlinx.serialization generated serializers
-keep,includedescriptorclasses class com.aura.**$$serializer { *; }
-keepclassmembers class com.aura.** { *** Companion; }
-keepclasseswithmembers class com.aura.** { kotlinx.serialization.KSerializer serializer(...); }
-keep class kotlinx.serialization.** { *; }
# MCP SDK + Ktor + Koog use reflection / service loaders
-keep class io.modelcontextprotocol.kotlin.sdk.** { *; }
-keep class io.ktor.** { *; }
-keep class ai.koog.** { *; }
-dontwarn ai.koog.**
-dontwarn io.ktor.**
# WebRTC JNI
-keep class org.webrtc.** { *; }
# ML Kit OCR
-keep class com.google.mlkit.** { *; }
-dontwarn com.google.mlkit.**
# Accessibility / IME / services are referenced from the manifest (kept by
# default), but keep their public entry points explicit.
-keep class com.aura.aura_ui.accessibility.AuraAccessibilityService { *; }
-keep class com.aura.aura_ui.ime.AuraKeyboardService { *; }
