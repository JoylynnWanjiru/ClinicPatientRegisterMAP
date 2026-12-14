# Afya Bora Clinic Patient Register

Java/XML Android application for registering and maintaining a shared clinic patient register for Afya Bora Health Centre.

Student: Joyline Njeri Wanjiru<br>
Registration number: C026-01-0761/2024<br>
Application ID: `com.joyline.afyaboraclinic`<br>
Firebase project: `clinic-c026-01-0761-2024`

## Features

- Email/password account creation and sign-in with Firebase Authentication.
- Patient create, search, update and delete operations.
- Firestore document IDs derived from the patient ID, for example `patients/P0001`.
- Real-time patient-list updates using a Firestore snapshot listener.
- Patient ID, name, gender, age, phone and ward validation.
- Ward filtering and admitted-only filtering.
- Duplicate patient-ID protection using a Firestore transaction.
- Confirmation dialog before deletion.
- Firestore rules that require authentication and validate the patient schema.

This is an academic prototype. All patient records used for testing must be fictitious.

## Requirements

- Android Studio with Gradle support.
- JDK 21 selected as the Gradle JVM. Java source compatibility is set to Java 17.
- Android SDK with API 36 and Android Build Tools 36.0.0.
- An Android phone with USB debugging enabled, or an Android emulator.
- A Firebase project with Cloud Firestore and Email/Password Authentication enabled.

## Firebase setup

1. Register the Android application with package name `com.joyline.afyaboraclinic` in project `clinic-c026-01-0761-2024`.
2. Place the genuine Firebase configuration file at `app/google-services.json`.
3. Enable **Authentication → Email/Password**.
4. Create the Standard Cloud Firestore database with database ID `(default)`.
5. Publish `firestore.rules`.

The application requires an authenticated Firebase user before patient data can be read or changed. Do not replace `google-services.json` with a fabricated file or commit private service-account credentials.

## Open, build and run

Open the repository root in Android Studio:

```text
C:\Users\Joyly\Documents\dekut 3.2\MOBILE APPLICATION PROGRAMMING\Clinic Patient Register
```

Select JDK 21 under **Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK**. Then sync the project and select the `app` run configuration.

### Physical Android phone

1. Enable **Developer options** and **USB debugging** on the phone.
2. Connect the phone with a data-capable USB cable.
3. Accept the USB debugging authorization prompt.
4. Select the phone in Android Studio and click **Run**.

### Command-line build

From the repository root:

```powershell
.\gradlew.bat assembleDebug
```

The debug APK is normally written to `app/build/outputs/apk/debug/app-debug.apk`. With a connected device, install it using:

```powershell
.\gradlew.bat installDebug
```

## First-use test data

Create an account from the sign-in screen, then use fictitious records such as:

| Patient ID | Full name | Gender | Age | Phone | Ward | Admitted |
|---|---|---|---:|---|---|---|
| P0001 | Amani Demo | Female | 24 | 0700000001 | Outpatient | No |
| P0002 | Neema Sample | Female | 29 | 0700000002 | Maternity | Yes |
| P0003 | Baraka Example | Male | 36 | 0100000003 | Surgical | Yes |

## Repository structure

```text
ClinicPatientRegister/
├── app/
│   ├── google-services.json
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/joyline/afyaboraclinic/
│       │   ├── LoginActivity.java
│       │   ├── MainActivity.java
│       │   ├── adapter/PatientAdapter.java
│       │   ├── model/Patient.java
│       │   └── util/PatientValidator.java
│       └── res/
│           ├── layout/
│           └── values/
├── evidence/01_interface_sketch/
├── firestore.rules
├── firestore.indexes.json
├── firebase.json
├── gradle/ and Gradle wrapper files
├── build.gradle
├── settings.gradle
└── README.md
```

See [docs/PROJECT_STRUCTURE.md](docs/PROJECT_STRUCTURE.md) for the responsibility of each project area.

## Firestore model

The `patients` collection stores one document per patient. The document ID equals `patientId`.

```text
patients/{patientId}
├── patientId: String
├── fullName: String
├── gender: String
├── age: Integer
├── phone: String
├── ward: String
└── admitted: Boolean
```

## Verification checklist

- Create a valid patient.
- Attempt the same patient ID again and verify duplicate rejection.
- Search for an existing and a nonexistent patient.
- Update phone, ward and admission status.
- Cancel and confirm deletion.
- Submit invalid IDs, names, ages, phones, genders and wards.
- Test ward, admitted-only and combined filters.
- Modify a fictitious patient in the Firestore Console and observe the list update without a refresh.
- Record the actual offline behavior; transactions require connectivity for strict duplicate prevention.

## Troubleshooting

- **Permission denied:** confirm the user is signed in and the published rules contain the authenticated `patients` rules.
- **Unavailable/offline:** confirm the phone has Wi-Fi or mobile data. USB provides debugging, not internet access.
- **Run disabled:** select the `app` configuration and the connected phone, then sync Gradle.
- **Gradle JVM error:** use JDK 21, not the unsupported JDK 25 selection.

## Academic references

The assignment and supplied design references are retained in the repository for traceability. They are source material for the project and are not substitutes for the final lab report deliverables.
