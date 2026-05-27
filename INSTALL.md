# 📱 Download & Install Budget App

## Option 1: Direct Download (Easiest) ⚡

### For Your Phone:
1. **On your Android phone**, open this link:
   ```
   https://github.com/YOUR_USERNAME/budget-app-android/releases/latest
   ```

2. Tap the **BudgetApp.apk** file to download

3. When prompted, go to:
   - **Settings → Apps → Special app access → Install unknown apps**
   - Find your browser or file manager
   - Toggle **"Allow from this source"** ON

4. Tap **BudgetApp.apk** in your Downloads folder → **Install**

5. Launch the app! 🎉

---

## Option 2: Using Your Computer

### If you have Android SDK installed:

```bash
# Build the app
cd ~/budget-app-android
./gradlew assembleRelease

# Install via USB (phone connected)
adb install app/build/outputs/apk/release/app-release-unsigned.apk
```

### If you just want the APK file:

```bash
# Navigate to the app folder
cd ~/budget-app-android

# The APK will be at:
app/build/outputs/apk/release/app-release-unsigned.apk

# Share it:
# - Email to yourself
# - Upload to Google Drive
# - Airdrop to phone (if Mac)
# - Use Telegram/WhatsApp to send to yourself
```

---

## Option 3: GitHub Releases (Recommended) 🌟

1. Go to your GitHub repo:
   ```
   https://github.com/YOUR_USERNAME/budget-app-android
   ```

2. Click **Releases** (right sidebar)

3. Click **Latest release**

4. Download **BudgetApp.apk**

5. Install on your phone (follow Option 1 steps 3-5)

---

## Quick Setup After Installation

Once installed:

1. **Create Account** - Sign up with email/password
2. **Link Bank** - Tap "Connect Bank" 
   - Select your Australian bank
   - Approve in bank app
   - App syncs transactions automatically
3. **Review Bills** - App shows detected recurring payments
4. **Set Goals** - Create savings targets
5. **View Dashboard** - See weekly savings potential

---

## Troubleshooting

### "App not installed"
- Check you have ≥200MB free space
- Ensure Android 5.0+ (check: Settings → About phone)
- Try again or clear Downloads folder

### "Unknown sources" toggle missing
- On newer Android, per-app permission in Settings → Apps → Special app access
- Select your file manager and enable

### Backend not connecting
- Ensure backend is running: `npm run dev` in ~/budget-app-project
- Check backend URL in app settings (tap ⚙️)

### Can't see downloaded file
- Open Files/Downloads app
- Swipe down to refresh
- Or search for "BudgetApp.apk"

---

## Need Help Building From Source?

If you want to customize the app:

```bash
# Open in Android Studio
cd ~/budget-app-android
# File → Open → Select this folder
# Then click "Run" ▶️
```

---

## 📊 What You Can Do

✅ Link multiple Australian banks (CBA, Westpac, St George, Bank Australia)  
✅ Auto-detect recurring bills  
✅ Manual expense tracking  
✅ Create savings goals  
✅ Get weekly budget recommendations  
✅ View spending analytics  

---

**Ready to download?** Scan this QR code with your phone:

```
[QR CODE: https://github.com/YOUR_USERNAME/budget-app-android/releases]
```

Or visit: **https://github.com/YOUR_USERNAME/budget-app-android/releases**

---

Made with ❤️ for smarter budgeting
