# Project Structure and Responsibilities

## Application layers

```text
UI layer
  LoginActivity.java      Authentication screen
  MainActivity.java       Patient form, actions, filters and listener lifecycle
  PatientAdapter.java     RecyclerView rendering and card selection

Domain/data layer
  Patient.java            Firestore-compatible patient model
  PatientValidator.java   Client-side validation and ward constraints
  FirebaseAuth            Authentication provider
  FirebaseFirestore       Remote persistence and real-time queries

Configuration and evidence
  AndroidManifest.xml     App entry points and permissions
  app/build.gradle        Android and Firebase dependencies
  firebase.json           Firestore rules/index configuration
  firestore.rules         Authenticated access and schema validation
  evidence/               Original interface sketch and later evidence assets
```

## Responsibility boundaries

- `LoginActivity` owns authentication only. It does not read or write patient documents.
- `MainActivity` coordinates form state and user actions. Firestore operations are kept close to the assignment workflow so the implementation remains explainable to an undergraduate student.
- `Patient` contains data and JavaBean-style accessors required by Firestore serialization.
- `PatientValidator` contains reusable client-side constraints and does not perform network work.
- `PatientAdapter` renders patients and reports card selection through a callback.
- `firestore.rules` is the server-side authority. Client validation improves usability but never replaces rules validation.

## Data flow

```text
User input
  -> PatientValidator
  -> Firebase Authentication session
  -> Firestore patients/{patientId}
  -> addSnapshotListener()
  -> PatientAdapter
  -> RecyclerView card
```

## Deliberate scope

The project uses a small activity-based structure rather than introducing a larger framework or dependency-injection layer. This keeps the implementation aligned with the lab requirements and makes each required operation easy to demonstrate. A production medical-records system would require stronger authorization, audit logging, privacy controls, testing, monitoring and a more formal data-access layer.
