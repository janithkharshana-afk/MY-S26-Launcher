MY S26 LAUNCHER - Android Studio Project
Version: 1.0
Target: Samsung Galaxy M02s / Android 12

මෙය install කළ හැකි compile කළ APK එකක් නොව Android Studio source project එකකි.

ඇතුළත් දේ:
- MY S26 Ultra Dark (black & blue) launcher home screen
- App drawer / installed app list
- App search
- Tap app icon to launch
- Date and clock display

සීමාවන්:
- මෙය Samsung One UI / Lock Screen / Quick Settings / Settings සම්පූර්ණයෙන් ප්‍රතිස්ථාපනය නොකරයි.
- Launcher එක default කළ විට Home button එකෙන් MY S26 වෙත පැමිණේ.
- Samsung lock screen සහ notification shade Samsung system එකෙන්ම පාලනය වේ.
- Icons සඳහා දැනට installed apps වල original icons භාවිතා වේ; වෙනම S26 icon pack ပါවෙන්නේ නැත.

APK build කිරීම:
1. Android Studio ස්ථාපනය කරන්න: https://developer.android.com/studio
2. Android Studio තුළ Open තෝරා MYS26_Launcher folder එක විවෘත කරන්න.
3. Gradle sync ඉවර වනතුරු රැඳී සිටින්න. Android SDK 35 ලබාගැනීමට ඉල්ලුවහොත් install කරන්න.
4. Build > Build Bundle(s) / APK(s) > Build APK(s) තෝරන්න.
5. APK එක app/build/outputs/apk/debug/app-debug.apk තුළ ලැබේ.
6. APK එක phone එකට යවා install කරන්න.
7. Settings > Apps > Choose default apps > Home app (හෝ Home screen) තුළ MY S26 Launcher තෝරන්න.
   Android version / Samsung menu අනුව මෙනු නාම වෙනස් විය හැක.

අවවාදය:
මෙම project එක compile කර device එකක පරීක්ෂා කර නැත. පළමු වරට default launcher මාරු කිරීමට පෙර Samsung One UI Home app එක මකා දැමීම හෝ disable කිරීම අවශ්‍ය නැත.
