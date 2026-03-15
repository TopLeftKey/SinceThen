-keep class androidx.lifecycle.DefaultLifecycleObserver
-keep class androidx.room.RoomDatabase
-keepclassmembers class * {
    @androidx.room.* <methods>;
    @androidx.room.* <fields>;
}
