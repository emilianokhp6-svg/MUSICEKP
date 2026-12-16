import re, shutil, pathlib
base = pathlib.Path('android/app/src/main')
jdir = base / 'java/com/musicflow/app'
jdir.mkdir(parents=True, exist_ok=True)
shutil.copy('patch/MainActivity.java', jdir / 'MainActivity.java')
shutil.copy('patch/KeepAliveService.java', jdir / 'KeepAliveService.java')

mf = base / 'AndroidManifest.xml'
s = mf.read_text()
perms = '''    <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
    <uses-permission android:name="android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK" />
    <uses-permission android:name="android.permission.WAKE_LOCK" />
    <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
'''
if 'FOREGROUND_SERVICE_MEDIA_PLAYBACK' not in s:
    s = s.replace('<application', perms + '    <application', 1)
    s = s.replace('</application>', '    <service android:name=".KeepAliveService" android:exported="false" android:foregroundServiceType="mediaPlayback" />\n    </application>', 1)
mf.write_text(s)
print('manifest ok')
