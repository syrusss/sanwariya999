# 🔧 Troubleshooting Guide - DhanKalyanMatka

## 🚨 Common Errors & Solutions

### 1. Gradle Sync Failed

#### Error: "Could not resolve all dependencies"

**Solution:**

```bash
# Clean project
./gradlew clean

# Refresh dependencies
./gradlew --refresh-dependencies

# Sync project in Android Studio
# File → Sync Project with Gradle Files
```

#### Error: "Build Tools version mismatch"

**Solution:**

1. Open SDK Manager (Tools → SDK Manager)
2. Go to "SDK Tools" tab
3. Install "Android SDK Build-Tools 34.0.0"
4. Sync project again

### 2. Java Version Issues

#### Error: "Java version not supported"

**Solution:**

1. File → Project Structure → SDK Location
2. Set "Gradle JDK" to version 11 or 17
3. Download JDK if not available:
   - JDK 11: https://adoptium.net/temurin/releases/?version=11
   - JDK 17: https://adoptium.net/temurin/releases/?version=17

### 3. Android SDK Issues

#### Error: "SDK not found"

**Solution:**

1. File → Project Structure → SDK Location
2. Set "Android SDK location" to:
   - Windows: `C:\Users\[Username]\AppData\Local\Android\Sdk`
   - macOS: `~/Library/Android/sdk`
   - Linux: `~/Android/Sdk`

#### Error: "Target SDK not found"

**Solution:**

1. Open SDK Manager (Tools → SDK Manager)
2. Go to "SDK Platforms" tab
3. Install "Android 14.0 (API 34)"

### 4. Build Errors

#### Error: "Cannot resolve symbol R"

**Solution:**

1. Build → Clean Project
2. Build → Rebuild Project
3. File → Invalidate Caches and Restart

#### Error: "Resource not found"

**Solution:**

1. Check if resource files exist in `res/` folder
2. Ensure resource names match exactly
3. Clean and rebuild project

### 5. Dependency Issues

#### Error: "Failed to resolve dependencies"

**Solution:**

1. Check internet connection
2. Add missing repositories in `build.gradle`:

```gradle
repositories {
    google()
    mavenCentral()
    maven { url 'https://jitpack.io' }
}
```

#### Error: "Version conflict"

**Solution:**

1. Check `build.gradle` for conflicting versions
2. Use consistent version numbers
3. Update to latest stable versions

### 6. Memory Issues

#### Error: "OutOfMemoryError during build"

**Solution:**

1. Increase Gradle memory in `gradle.properties`:

```properties
org.gradle.jvmargs=-Xmx4096m -XX:MaxPermSize=512m
```

2. Close other applications
3. Restart Android Studio

### 7. Emulator Issues

#### Error: "Emulator not starting"

**Solution:**

1. Tools → AVD Manager
2. Delete existing AVD
3. Create new AVD with API 21+
4. Enable "Use Host GPU" in AVD settings

### 8. Device Connection Issues

#### Error: "Device not recognized"

**Solution:**

1. Enable Developer Options on device
2. Enable USB Debugging
3. Install device drivers
4. Try different USB cable/port

## 🔄 Step-by-Step Recovery

### If Project Won't Open:

1. Close Android Studio
2. Delete `.idea` folder from project
3. Delete `.gradle` folder from project
4. Reopen project in Android Studio

### If Build Always Fails:

1. File → Invalidate Caches and Restart
2. After restart, sync project
3. Clean and rebuild
4. Check error logs for specific issues

### If Dependencies Won't Download:

1. Check firewall settings
2. Try using VPN
3. Clear Gradle cache:

```bash
./gradlew cleanBuildCache
```

## 📱 Testing Checklist

### Before Running:

- [ ] Gradle sync successful
- [ ] No build errors
- [ ] Device/emulator connected
- [ ] USB debugging enabled (for device)

### After Running:

- [ ] App installs successfully
- [ ] App launches without crashes
- [ ] All features working
- [ ] No runtime errors

## 🆘 Emergency Recovery

### Last Resort - Fresh Setup:

1. Backup your code changes
2. Delete entire project folder
3. Extract project again
4. Follow setup guide from scratch

### Contact Support:

- Check Android Studio logs
- Search error messages online
- Check Stack Overflow for similar issues
- Review project documentation

## 📋 Quick Commands

```bash
# Clean project
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Run tests
./gradlew test

# Check dependencies
./gradlew dependencies

# Refresh dependencies
./gradlew --refresh-dependencies
```

## 🎯 Success Indicators

✅ **Project opens without errors**
✅ **Gradle sync completes**
✅ **Build successful**
✅ **App runs on device/emulator**
✅ **All features functional**

---

**Remember: Most issues can be resolved with clean/rebuild cycles and proper dependency management! 🚀**



