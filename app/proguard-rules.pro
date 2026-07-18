# Reglas de ProGuard/R8 del proyecto.

# Modelos serializados con Gson: conservar campos y anotaciones.
-keep class cl.mpizarro.sismos.data.model.** { *; }
-keepattributes Signature
-keepattributes *Annotation*

# Retrofit
-keepattributes Exceptions
-if interface * { @retrofit2.http.* <methods>; }
-keep,allowobfuscation interface <1>
