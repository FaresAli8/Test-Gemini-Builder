# خطوات بناء تطبيق ماسح QR الذكي

هذا المشروع مبني باستخدام Jetpack Compose و CameraX.

### المتطلبات:
- تثبيت Java JDK 17.
- أندرويد SDK مثبت.

### أوامر البناء:

1. **إعطاء صلاحيات التنفيذ للملف (في أنظمة Linux/Mac):**
   ```bash
   chmod +x gradlew
   ```

2. **بناء نسخة الـ APK:**
   ```bash
   ./gradlew assembleDebug
   ```

3. **موقع الملف الناتج:**
   ستجد الـ APK بعد انتهاء البناء في المسار التالي:
   `app/build/outputs/apk/debug/app-debug.apk`

4. **التثبيت على الهاتف:**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```