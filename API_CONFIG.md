# 🔗 API Configuration Guide - DhanKalyanMatka

## 📍 **Current Production API Base URL:**

```
https://kolkataffofficial.online/adminkolkataff/
```

## 🔧 **How to Switch to Local API:**

### **Option 1: Quick Change (Recommended for Testing)**

Edit `app/src/main/java/com/kolkataffplayResultAp/Connection/AppConfig.java`:

```java
// Change this line:
public static String BASE_URL = "http://10.0.2.2:8080/"; // For Android Emulator
// OR
public static String BASE_URL = "http://192.168.1.100:8080/"; // For Physical Device (your local IP)
// OR
public static String BASE_URL = "http://localhost:8080/"; // For local testing
```

### **Option 2: Environment-based Configuration**

Create a build variant system to switch between environments.

## 📋 **Complete API Endpoints List:**

### **Authentication & User Management:**

- `POST api/otpVerificationRegistration.php` - Send/Verify OTP for Registration
- `POST api/userRegistration.php` - User Registration
- `POST api/userLogin.php` - User Login
- `POST api/forgatePassword.php` - Forgot Password
- `POST api/change_password.php` - Change Password
- `POST api/passcode.php` - Verify Passcode
- `POST api/forgatePasscode.php` - Forgot Passcode

### **Profile & Member Details:**

- `POST api/getMemberDetail.php` - Get Member Details
- `POST api/membeProfileDetails.php` - Get Profile Details
- `POST api/updateMemberPaymentDetails.php` - Update Payment Details

### **Games & Betting:**

- `POST api/game.php` - Get Game Details
- `POST api/selectGame.php` - Get Tab Game List
- `POST api/setBet.php` - Set Betting Details
- `POST api/starLineBat.php` - Star Line Betting
- `POST api/bat_number_game.php` - Get Game Number
- `POST api/jantari_betting.php` - Jantari Betting
- `POST api/openGame.php` - Open Game Betting
- `POST api/rouletteBat.php` - Roulette Betting
- `POST api/sangamBat.php` - Sangam Betting

### **Markets & Charts:**

- `POST api/getDelhiMarket.php` - Get Delhi Market
- `POST api/getMarketDetails.php` - Get Market Details
- `POST api/getMarketChartList.php` - Get Market Chart List
- `POST api/starLineMarketList.php` - Get Star Line Market
- `POST api/starLineChart.php` - Get Star Line Chart

### **Transactions & History:**

- `POST api/transectionHistory.php` - Get Transaction History
- `POST api/getdelhiBidHistory.php` - Get Delhi Bid History
- `POST api/GetWinningTransactionDetails.php` - Get Winning Details
- `POST api/getDelhiWinningHistory.php` - Get Delhi Winning History
- `POST api/GetWalletTransactionHistory.php` - Get Wallet History
- `POST api/rouletteTrasectionHistory.php` - Get Roulette History
- `POST api/starLineTrasectionHistory.php` - Get Star Line History

### **Wallet & Payments:**

- `POST api/addMoney.php` - Add Money
- `POST api/transectionId.php` - Get Transaction ID
- `POST api/withdrawalrequest.php` - Withdraw Points
- `POST api/moneytransfer.php` - Money Transfer

### **Chat & Notifications:**

- `POST api/getMessages.php` - Get Messages
- `POST api/sendMessage.php` - Send Message
- `POST api/UploadMessageImage.php` - Upload Message Image
- `POST api/getNotificationList.php` - Get Notifications
- `POST api/sendNotficationDetails.php` - Send Notification Token

### **Other Features:**

- `POST api/gameRate.php` - Get Game Rates
- `POST api/rouletteGameList.php` - Get Roulette Game List
- `POST api/roulettewinnumber.php` - Get Roulette Winning Numbers
- `POST api/starLineRate.php` - Get Star Line Rates
- `POST api/GetRoulettBet.php` - Get Roulette Bets
- `POST api/offers.php` - Get Offers
- `POST api/admin_details.php` - Get Admin Details
- `POST api/getReferEarnDetail.php` - Get Refer & Earn Details
- `POST api/startLineBid.php` - Set Star Line Bid

## 🚀 **Local Development Setup:**

### **1. Update Base URL:**

```java
// In AppConfig.java
public static String BASE_URL = "http://YOUR_LOCAL_IP:PORT/";
```

### **2. Ensure Local Server:**

- Your local server should be running on the specified port
- All API endpoints should be accessible at `http://YOUR_LOCAL_IP:PORT/api/`
- Database should be properly configured

### **3. Test Connection:**

- Use a simple endpoint like `api/admin_details.php` to test
- Check Android Studio logs for any connection errors

## 🔄 **Switch Back to Production:**

```java
public static String BASE_URL = "https://kolkataffofficial.online/adminkolkataff/";
```

## 📱 **Device-Specific IP Addresses:**

- **Android Emulator**: `10.0.2.2` (points to host machine's localhost)
- **Physical Device**: Use your computer's local IP (e.g., `192.168.1.100`)
- **Same Network**: Ensure device and computer are on same WiFi network

## ⚠️ **Important Notes:**

1. **HTTP vs HTTPS**: Local development usually uses HTTP, production uses HTTPS
2. **Network Security**: Android 9+ requires network security config for HTTP
3. **Port Configuration**: Ensure your local server is accessible on the specified port
4. **CORS**: If using web-based local server, ensure CORS is properly configured

---

**Ready to test with your local APIs! 🎯**


