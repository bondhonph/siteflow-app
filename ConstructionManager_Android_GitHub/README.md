# SiteFlow — Construction Manager (Android App)

Native Android app built with **Kotlin**, **Jetpack Compose**, **Material 3**, and **Room Database**, structured directly from `Construction_App_Template.xlsx`.

## Modules Included (8 Tables)
1. **Users** (`UserEntity`) — Admin, Partner, Manager, Staff roles + AssignedProject & RoutePlan
2. **Projects** (`ProjectEntity`) — Site Name, Location, Work Type, Assigned Staff
3. **Stock** (`StockEntity`) — Material Name, Quantity, Site, Status, Photo URI
4. **Delivery** (`DeliveryEntity`) — Vehicle No, Driver, Supplier, Project ID, Status, Photo URI
5. **Subcontractors** (`SubcontractorEntity`) — Name, Mobile, Payment, Work, Project ID
6. **Finance** (`FinanceEntity`) — Staff ID, Cash in Hand, Notes, Profit/Loss
7. **Meetings** (`MeetingEntity`) — Title, Date, Notes, Project ID
8. **Location** (`LocationEntity`) — Staff ID, Latitude, Longitude, Timestamp

## How to Build APK in Android Studio
1. Extract this ZIP file.
2. Open **Android Studio** (Ladybug or newer) → **Open** → select the `ConstructionManager_Android` folder.
3. Wait for Gradle Sync to finish (requires internet for Maven dependencies).
4. Connect your Android phone (USB Debugging enabled) or start an Emulator, then click **Run** (or go to **Build → Build Bundle(s) / APK(s) → Build APK(s)**).
