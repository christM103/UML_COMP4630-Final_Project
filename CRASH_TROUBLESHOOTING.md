# App Crash Troubleshooting Guide

## Step 1: Get the Crash Log
In Android Studio:
1. Run the app
2. Open **Logcat** tab (bottom of screen)
3. Look for red error messages
4. Share the stacktrace (lines starting with "at com.mobileapp.defineit...")

## Step 2: Common Fixes

### Fix 1: Clean and Rebuild
```
Build > Clean Project
Build > Rebuild Project
```
This regenerates Room database code and view bindings.

### Fix 2: Invalidate Caches
```
File > Invalidate Caches > Invalidate and Restart
```

### Fix 3: Sync Gradle
```
File > Sync Project with Gradle Files
```

## Step 3: Check These Issues

### Room Database Not Generated
**Symptom**: `AppDatabase_Impl` not found
**Fix**: Rebuild project (Fix 1 above)

### View Binding Issue
**Symptom**: Null pointer or binding not found
**Check**: `buildFeatures { viewBinding = true }` in build.gradle (already set)

### Navigation Crash
**Symptom**: Fragment not found or navigation error
**Check**: All fragment IDs in menu_drawer.xml match nav_graph.xml (already correct)

### Theme Crash
**Symptom**: Resources not found
**Check**: Theme.DefineIt exists in themes.xml (already exists)

## Step 4: Test Basic Functionality

### Test 1: Comment Out Room Code
In `MainActivity.java`, temporarily comment out lines 45-56 (drawer setup):
```java
// toggle = new ActionBarDrawerToggle(...);
// drawerLayout.addDrawerListener(toggle);
// toggle.syncState();
// NavigationUI.setupWithNavController(binding.navView, navController);
```

If app runs, the issue is with drawer/navigation setup.

### Test 2: Check Gradle Build Output
In Android Studio:
1. Open "Build" tab (bottom)
2. Look for annotation processor warnings
3. Room should generate: AppDatabase_Impl, WordDao_Impl

## Most Likely Causes (Based on Recent Changes)

1. **Room not compiled** - Solution: Clean + Rebuild
2. **Java version conflict** - Solution: Use Java 17 in Android Studio
3. **View binding ID mismatch** - Solution: Check layout XML files
4. **Navigation component issue** - Solution: Check nav_graph.xml

## Next Steps

1. Try Fix 1 (Clean and Rebuild)
2. If still crashes, share Logcat error
3. We'll fix the exact issue based on the error message
