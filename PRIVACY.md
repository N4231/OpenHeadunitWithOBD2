# Privacy Policy for Open Headunit with OBD2 (Modified Fork)

**Last updated:** December 23, 2026

> **Fork Notice / 改変版に関する注記:**
> This document applies to **Open Headunit with OBD2** (`com.n4231.openheadunitwithobd2`), an **unofficial modified fork** maintained by **N4231** based on **Open Headunit** originally developed by **André Rinas**.
> This modified version is **not** affiliated with, endorsed by, or maintained by André Rinas. Please direct all questions, privacy inquiries, and bug reports regarding this modified version to the fork repository below—**not** to the original author.

This Privacy Policy outlines how **Open Headunit with OBD2** handles device data and permissions.

---

## 1. Developer and Application Identification

- **Application Name:** Open Headunit with OBD2 (Modified Fork of Open Headunit)
- **Package Name:** `com.n4231.openheadunitwithobd2`
- **Fork Maintainer:** N4231
- **Fork Repository & Contact:** https://github.com/N4231/OpenHeadunitWithOBD2 (GitHub Issues)
- **Original Upstream Project:** Open Headunit by André Rinas (https://github.com/andreknieriem/open-headunit)

---

## 2. No Collection of Personal Data

**Open Headunit with OBD2 does NOT collect, store, track, sell, or share any personal user data.**

The application functions strictly as a local display, sensor, and input receiver for your Android smartphone using the Android Auto Protocol (AAP). All data displayed on the screen (such as navigation maps, music metadata, messages, and contacts) remains on your connected phone and is processed directly by the official Android Auto application installed on that phone, subject to Google's Privacy Policy.

---

## 3. Permissions and Sensitive Data Usage

Open Headunit with OBD2 requests specific system permissions exclusively to fulfill its core automotive projection and local sensor/OBD2 functions:

- **Microphone (`RECORD_AUDIO`, `FOREGROUND_SERVICE_MICROPHONE`):**
  - **Purpose:** Used solely when you initiate a voice query (e.g. Google Assistant, voice commands, or in-car messaging) to capture your voice via the head unit's microphone and stream it in real-time to Android Auto on your phone.
  - **No Recording or Storage:** Voice audio is streamed directly through the local protocol connection. The app **never** saves, records to disk, analyzes, or transmits audio data to any third-party or remote server.
- **Location (`ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`):**
  - **Purpose:** If the "GPS for Navigation" setting is enabled, the app reads the vehicle/tablet hardware GPS fix and speed to pass it to Android Auto on your phone, providing more accurate navigation in tunnels or poor reception areas.
  - **Background location (`ACCESS_BACKGROUND_LOCATION`, GitHub builds only):** Declared so that you can choose "Allow all the time" in the system's permission settings. Android 10 and newer otherwise give no location to a session that starts while the app is not on screen (auto-start at boot, automation). The app never asks for it by itself, and it is used for the same purpose only: passing the GPS fix to Android Auto during a session.
  - **No Tracking:** Location data is processed strictly in real-time. We **never** store, log, track, or share your location or movement history.
- **Foreground Service (`FOREGROUND_SERVICE_CONNECTED_DEVICE`, `FOREGROUND_SERVICE_MEDIA_PLAYBACK`, `FOREGROUND_SERVICE_MICROPHONE`):**
  - Required by Android to maintain the active projection session, audio playback, temporary microphone capture, and local ELM327 Bluetooth OBD2 communication while in use.
- **USB / Bluetooth / Wi-Fi (`BLUETOOTH_CONNECT`, `BLUETOOTH_SCAN`, `NEARBY_WIFI_DEVICES`, `CHANGE_NETWORK_STATE`):**
  - Used strictly to discover, pair, and maintain local hardware connections (USB-OTG, Wi-Fi Direct, Hotspot) between the head unit and your phone, and—in this modified fork—to communicate locally with a user-selected ELM327-compatible Bluetooth OBD2 adapter to read vehicle speed.
  - **Local Sensor & OBD2 Processing Only:** Vehicle speed read from the OBD2 adapter and device motion sensors (gyroscope, accelerometer, compass) are forwarded strictly locally to Android Auto during an active session and are **never** logged remotely, stored as history, or transmitted to any external server.

---

## 4. Third-Party Services and Tracking

- **No Analytics:** Open Headunit with OBD2 contains no analytics SDKs (no Google Analytics, Firebase, or third-party telemetry).
- **No Advertising:** The application is completely ad-free and contains no advertising libraries.
- **No Data Sharing:** No device information, vehicle/OBD2 data, usage metrics, or user telemetry is ever shared with or sold to third parties.

---

## 5. Data Security and Storage

All application settings, display configurations, OBD2 adapter address preferences, and user preferences are stored strictly locally on your device in private application storage (`SharedPreferences`). No user data is ever sent to or stored on external servers. Uninstalling the app removes all stored configuration data immediately.

---

## 6. Changes to This Policy

We may update this Privacy Policy from time to time to reflect improvements or regulatory changes. Any updates will be published with a revised "Last updated" date.

---

## 7. Contact Us

If you have questions, feedback, or concerns regarding this Privacy Policy or the data practices of **Open Headunit with OBD2**, please contact the fork maintainer via GitHub Issues:

- **Fork Maintainer:** N4231
- **Fork Repository / Issues:** https://github.com/N4231/OpenHeadunitWithOBD2/issues

> **Note:** For the unmodified original **Open Headunit** application (`com.andrerinas.headunitrevived`), please refer to the upstream repository at https://github.com/andreknieriem/open-headunit. Do not contact the original upstream author regarding this modified fork.
