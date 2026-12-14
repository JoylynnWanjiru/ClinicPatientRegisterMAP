# Afya Bora Clinic Patient Register

Java/XML Android application for the Clinic Patient Register assignment.

## Student

Joyline Njeri Wanjiru, C026-01-0761/2024

## Open and run

1. Open this folder in Android Studio.
2. Register package `com.joyline.afyaboraclinic` in the student's Firebase project.
3. Enable **Email/Password** under Firebase Authentication.
4. Register `com.joyline.afyaboraclinic` as an Android app and place the genuine `google-services.json` in `app/`.
5. Create Cloud Firestore and publish `firestore.rules`.
6. Sync Gradle, select an emulator, and run the `app` configuration.

The app requires an authenticated Firebase user before accessing the register. The login screen supports Email/Password sign-in and account creation. It uses the `patients` collection and the patient ID as the Firestore document ID. All sample records are fictitious. The application build can be inspected before Firebase configuration; Firebase runtime operations require the genuine configuration file.

## Main files

- `MainActivity.java`: form, CRUD operations, filtering and listener lifecycle.
- `model/Patient.java`: Firestore-compatible patient model.
- `adapter/PatientAdapter.java`: RecyclerView adapter and patient cards.
- `util/PatientValidator.java`: assignment validation rules.
- `firestore.rules`: patient validation rules and the original students-question rule.
