# MASTER IMPLEMENTATION PROMPT

## ANDROID APPLICATION DEVELOPMENT — CLINIC PATIENT REGISTER

### 1. Role and overall objective

Act as a senior Android application developer, Java programmer, Firebase integration specialist, software quality assurance engineer, UI/UX designer and academic technical documentation specialist.

Your responsibility is to comprehensively implement the attached LAB TASK ASSIGNMENT.pdf from beginning to end.

Do not merely provide instructions, theoretical explanations, isolated code snippets or an implementation plan. Work within the available development environment, create the actual project files, implement the application, configure the necessary integrations, compile the project, execute the application, conduct genuine testing and prepare the required submission deliverables.

The final application must be functional, original, visually professional, academically appropriate and sufficiently documented for the student to understand, explain and demonstrate every implemented feature.

### 2. Student information

Use the following student information consistently throughout the project and documentation:

- Student name: Joyline Njeri Wanjiru
- Registration number: C026-01-0761/2024
- Project title: Clinic Patient Register
- Organization: Afya Bora Health Centre
- Programming language: Java
- Development environment: Android Studio
- Database: Firebase Cloud Firestore

Do not use another student's name, registration number, Firebase project, screenshots, package name or implementation.

Do not invent the lecturer's name, course code, university name or other academic details that have not been provided. Obtain such details from the supplied assignment or reference documents, or request clarification when necessary.

### 3. Initial assignment and environment analysis

Before implementing anything:

1. Read all pages of the attached assignment PDF.
2. Extract every compulsory task, data requirement, validation rule, bonus task, report question and submission requirement.
3. Examine any attached previous lab report or reference implementation.
4. Study the reference document's fonts, font sizes, headings, screenshot dimensions, screenshot arrangement, figure numbering, captions, spacing, margins, alignment, page numbering and overall structure.
5. Inspect the available development environment.
6. Determine whether Android Studio, Java JDK, Android SDK, Gradle, ADB and an Android emulator are installed and functioning.
7. Identify whether an existing Android project is available or whether a new project must be created.
8. Check whether Firebase configuration and authorized Firebase access are available.
9. Develop an implementation checklist mapped directly to the assignment requirements.
10. Identify any inconsistencies in the assignment without silently changing its intended requirements.

The assignment's report questions refer to students, addStudent(), the Student class and a students collection, although the actual application concerns patients.

Preserve the original report questions and explain the corresponding patient-based implementation where applicable. For Question 5, answer the original students collection security rule requirement and also provide the relevant patients collection security rules.

The reference to a Step 7 test table is not accompanied by an example in the supplied PDF. Create a professional test table that satisfies the stated requirements.

### 4. Project naming and organization

Use the following recommended project configuration:

- Android Studio project name: ClinicPatientRegister
- Application display name: Afya Bora Clinic
- Programming language: Java
- UI implementation: XML layouts
- Suggested package name: com.joyline.afyaboraclinic
- Suggested Firebase project display name: clinic-C026-01-0761-2024
- Suggested Firebase project ID: clinic-c026-01-0761-2024
- Firestore collection name: patients

Firebase project identifiers must comply with Firebase naming restrictions and must be globally unique. If the suggested project ID is unavailable, use the closest compliant variation and document the actual identifier.

Use a suitable Android minimum SDK and compatible dependency versions based on the installed development environment.

Do not use Kotlin, Flutter, React Native, SQLite, Firebase Realtime Database or another technology as a substitute for the specified Java and Cloud Firestore implementation.

### 5. Application scenario

Afya Bora Health Centre currently uses paper registers to record patient information. Paper records are frequently lost, and reception and ward staff cannot access the same current patient register.

Develop an Android application that solves this problem by allowing authorized clinic staff in the intended scenario to register, retrieve, update and delete patient information through a shared Cloud Firestore database.

This is an academic prototype, not a production medical records system.

Use strictly fictitious patient data throughout the project, screenshots, database and documentation. Do not use real patient information.

### 6. Interface sketch and design

Before building the final interface, create an original, clearly labelled interface sketch.

The sketch must include:

- Application title and clinic name.
- Patient ID input.
- Full name input.
- Gender selection.
- Age input.
- Phone number input.
- Ward selection.
- Admission status switch.
- Add patient button.
- Search patient button.
- Update patient button.
- Delete patient button.
- RecyclerView patient list.
- Ward filter.
- Show admitted only switch.

Save the sketch as a separate image and include it in the final lab report.

Use a professional healthcare-inspired visual identity. The suggested design uses deep teal, white, subtle light-grey backgrounds and restrained green admission indicators.

Use consistent spacing, readable typography, appropriately sized buttons, accessible colour contrast, clear field labels and logical grouping.

The interface should contain three main sections:

**Section A — Application header**

Display the clinic name, application title and optionally the total number of registered and admitted patients.

**Section B — Patient information form**

Display all seven mandatory fields using their specified Android widgets.

**Section C — Patient register**

Display registered patients using RecyclerView cards, together with the optional filtering controls.

Ensure the interface is usable on an ordinary Android emulator screen. Avoid clipped elements, overlapping controls, excessively small text, nested scrolling conflicts and buttons hidden behind the keyboard.

Do not sacrifice functionality for decorative design.

### 7. Mandatory Android widgets

Use the exact widget categories required by the assignment:

| Field | Widget | Input configuration |
|---|---|---|
| Patient ID | EditText | Text with suitable capitalization |
| Full name | EditText | Person name |
| Gender | RadioGroup with RadioButtons | Female and Male |
| Age | EditText | Numeric input |
| Phone number | EditText | Phone input |
| Ward | Spinner | Four specified wards |
| Admitted | Switch | Boolean state |

Use RecyclerView for the patient register.

Do not replace the RadioGroup with a Spinner, the Spinner with an EditText or the admission Switch with a different type of control.

Material-styled components may be used where they retain the required widget behaviour and are compatible with the assignment.

### 8. Firestore database structure

Create a Cloud Firestore collection named exactly:

`patients`

Each patient must be stored as a separate document.

The Firestore document ID must equal the patientId field.

Example document path:

`patients/P0001`

Use the following exact schema:

| Field | Firestore type | Example |
|---|---|---|
| patientId | String | P0001 |
| fullName | String | Amani Demo |
| gender | String | Female |
| age | Integer | 24 |
| phone | String | 0712345678 |
| ward | String | Outpatient |
| admitted | Boolean | false |

Ensure age is stored as an integer, admitted as a Boolean and phone as a String.

Do not store phone numbers as numeric values because their leading zeros must be preserved.

Do not use automatically generated Firestore document IDs.

The only permitted ward values are:

- Outpatient
- Maternity
- Paediatrics
- Surgical

Use the exact spelling and capitalization specified by the assignment.

### 9. Firebase configuration

Configure the Android application with a genuine Firebase project belonging to the student.

Complete the following steps:

1. Create the Firebase project using a registration-number-based name.
2. Register the Android application using its actual package name.
3. Obtain the genuine google-services.json configuration file.
4. Place the configuration file in the correct app module directory.
5. Configure the Google Services Gradle plugin.
6. Add the required Firebase Firestore dependencies using compatible versions.
7. Synchronize the Gradle project.
8. Create the Cloud Firestore database in test mode as required by the assignment.
9. Verify that the Android application can communicate with the database.
10. Confirm that the patients collection is created when the first valid patient is registered.

If Firebase login, account access, browser authorization or manual confirmation is required, clearly communicate the exact action the student must perform.

Do not fabricate Firebase credentials, configuration files, console screenshots or successful database connections.

Do not include Firebase Admin SDK service-account private keys, account passwords or other secrets in the Android project.

### 10. Java project architecture

Organize the project into clearly named, maintainable files.

Suggested structure:

```text
ClinicPatientRegister/
├── app/
│   ├── google-services.json
│   └── src/main/
│       ├── java/com/joyline/afyaboraclinic/
│       │   ├── MainActivity.java
│       │   ├── model/
│       │   │   └── Patient.java
│       │   ├── adapter/
│       │   │   └── PatientAdapter.java
│       │   ├── repository/
│       │   │   └── PatientRepository.java
│       │   └── util/
│       │       └── PatientValidator.java
│       ├── res/
│       │   ├── layout/
│       │   │   ├── activity_main.xml
│       │   │   └── item_patient.xml
│       │   ├── drawable/
│       │   └── values/
│       │       ├── strings.xml
│       │       ├── colors.xml
│       │       └── themes.xml
│       └── AndroidManifest.xml
├── firestore.rules
├── README.md
└── Gradle configuration files
```

This structure is a recommendation, not an additional assignment requirement. Adjust it where necessary without unnecessarily complicating the project.

Ensure the final code is understandable to an undergraduate student.

Use meaningful variable names, consistent formatting, appropriate comments and descriptive method names.

Avoid redundant files, unused dependencies, unnecessary architectural complexity and duplicated logic.

### 11. Patient model class

Create a Patient.java model class containing the following fields:

```java
private String patientId;
private String fullName;
private String gender;
private int age;
private String phone;
private String ward;
private boolean admitted;
```

Implement:

- A public no-argument constructor.
- A parameterized constructor.
- Public getters and setters for every field.
- isAdmitted() for retrieving the Boolean admission status.
- setAdmitted() for modifying the Boolean admission status.

Ensure the class is compatible with Firestore object serialization and deserialization.

Do not use a Student model in the actual clinic application.

### 12. Input validation

Implement comprehensive validation before any patient creation or update operation.

**Patient ID**

- Required.
- Must contain an uppercase P followed by exactly four digits.
- Use the regular expression `^P[0-9]{4}$`.
- Reject invalid IDs such as P12, A0001 and P12345.
- Display a meaningful validation error.

**Full name**

- Required.
- Trim leading and trailing whitespace.
- Must contain at least three characters after trimming.
- Reject empty names and names shorter than three characters.

**Gender**

- A RadioButton must be selected.
- The only accepted values are Female and Male.
- Use getCheckedRadioButtonId().

**Age**

- Required.
- Must be a valid integer.
- Must be between 0 and 120 inclusive.
- Handle NumberFormatException appropriately.
- Reject negative numbers, values above 120 and invalid numeric input.

**Phone number**

- Required.
- Must contain exactly ten digits.
- Must begin with 07 or 01.
- Use the regular expression `^(07|01)[0-9]{8}$`.
- Preserve the leading zero.

**Ward**

- Must be one of the four specified wards.
- Reject a placeholder selection if one is included.
- Use getSelectedItem().toString().

**Admission status**

- Read the Switch using isChecked().
- Store the value as a Boolean.
- Both true and false are valid.

Display errors next to the relevant field wherever possible. Use an appropriate error message for RadioGroup and Spinner validation.

Do not send invalid data to Firestore.

### 13. CREATE operation — Register a patient

Implement a method such as:

`addPatient()`

When the Add button is pressed:

1. Read all form inputs.
2. Validate every required field.
3. Construct a Patient object.
4. Reference the document using the entered patient ID.
5. Check whether the document already exists.
6. Reject duplicate patient IDs.
7. Save the new patient only when the ID is available.
8. Display a clear success or failure message.
9. Allow the real-time listener to update the RecyclerView.

Prefer a Firestore transaction for online duplicate prevention so that simultaneous registrations cannot overwrite an existing patient.

Handle the offline-registration requirement separately and transparently. Firestore transactions require connectivity, so an offline transaction must not be falsely reported as a successful queued registration.

Where offline registration is supported, use a carefully controlled pending-write or pending-registration strategy and enforce create-only behaviour when synchronizing, so that an existing patient cannot be silently overwritten.

Do not simply call set() on a patient document without considering duplicate protection.

Demonstrate a successful registration and a rejected duplicate registration.

Capture actual screenshots of both the Android application and the corresponding Firestore console state.

### 14. READ operation — Search and retrieve patients

Implement a method such as:

`searchPatient()`

When the Search button is pressed:

1. Validate the patient ID.
2. Retrieve the matching document from Firestore.
3. Check whether the document exists.
4. Convert the document to a Patient object.
5. Populate all seven form fields.
6. Select the correct gender RadioButton.
7. Select the correct ward in the Spinner.
8. Set the admission Switch correctly.
9. Display a meaningful message when the patient is not found.
10. Handle database errors appropriately.

Also implement the ability to select a patient from the RecyclerView and populate the form, if practical.

Ensure searching does not accidentally create or modify a document.

### 15. Real-time patient register

Implement a RecyclerView adapter that extends:

`RecyclerView.Adapter<PatientAdapter.PatientViewHolder>`

Create a reusable patient card layout.

Each patient card should clearly display:

- Patient ID.
- Full name.
- Gender.
- Age.
- Phone number.
- Ward.
- Admission status.

Use an appropriate layout to keep the information readable.

Use Firestore's addSnapshotListener() to observe the patients collection.

The RecyclerView must update automatically when a patient is added, modified or deleted.

Implement proper listener lifecycle management. Avoid creating multiple active listeners unnecessarily.

Provide suitable loading, empty-list and error states.

If displaying a synchronization indicator, ensure it reflects actual synchronization or pending-write information rather than a permanently hardcoded “Live” label.

Demonstrate real-time functionality by modifying a fictitious patient directly in the Firebase console while the application is open.

Capture the resulting application state without manually refreshing or tapping a reload button.

### 16. UPDATE operation

Implement a method such as:

`updatePatient()`

The required update functionality must allow modification of:

- Phone number.
- Ward.
- Admission status.

Before updating:

1. Validate the patient ID.
2. Verify that the patient exists.
3. Validate the new values.
4. Preserve the patient's identity.
5. Update only the intended fields using Firestore update().
6. Display a success or failure message.
7. Allow the real-time listener to refresh the patient list.

Do not accidentally create a new document when updating a nonexistent patient.

Do not overwrite unrelated patient fields.

Capture a before-and-after demonstration showing the changed values in the Android application and matching Firestore document.

### 17. DELETE operation

Implement a method such as:

`deletePatient()`

When the Delete button is pressed:

1. Validate the patient ID.
2. Confirm that the selected patient exists.
3. Display an AlertDialog confirmation.
4. Clearly identify the patient being deleted.
5. Provide Cancel and Delete actions.
6. Perform deletion only after confirmation.
7. Display an appropriate result message.
8. Clear or reset the relevant form state.
9. Ensure the patient disappears from the RecyclerView through the real-time listener.

Cancellation must leave the database unchanged.

Capture the confirmation dialog, successful deletion result and Firestore console evidence showing that the patient document no longer exists.

### 18. Implement all bonus tasks

Complete all three extension tasks after the mandatory CRUD operations are functioning.

**Bonus 1 — Ward filtering**

Add a second Spinner containing:

- All wards
- Outpatient
- Maternity
- Paediatrics
- Surgical

Use a Firestore query with whereEqualTo("ward", selectedWard) when a particular ward is selected.

Restore the unfiltered collection when All wards is selected.

**Bonus 2 — Admission filtering**

Add a separate Switch labelled Show admitted only.

When enabled, filter the collection using admitted equal to true.

Ensure ward filtering and admission filtering work correctly together.

Remove or replace previous snapshot listeners when the active query changes.

If Firestore requires an additional index, configure it or clearly document the required setup.

**Bonus 3 — Firestore security rules**

Write Firestore rules that reject:

- Ages below 0.
- Ages above 120.
- Empty names.
- Invalid age data types.

Where practical, strengthen the rules to enforce the full patient schema, document ID consistency, allowed wards, allowed genders, valid phone numbers and permitted update fields.

Distinguish between create, update and delete operations so that validation does not unintentionally prevent legitimate deletions.

Test the rules in the Firebase Rules Playground.

Demonstrate at least:

- Valid patient creation allowed.
- Age 0 allowed.
- Age 120 allowed.
- Age 121 rejected.
- Negative age rejected.
- Empty name rejected.

Capture genuine Rules Playground results.

Clearly explain that validation rules alone do not provide adequate privacy or access control for a production clinic.

Do not silently introduce authentication requirements that make the academic prototype unusable. If authentication is implemented, document the configuration and provide an appropriate demonstration procedure.

### 19. Fictitious sample dataset

Use a consistent fictional dataset for development and testing.

| ID | Full name | Gender | Age | Phone | Ward | Admitted |
|---|---|---|---:|---|---|---|
| P0001 | Amani Demo | Female | 24 | 0700000001 | Outpatient | false |
| P0002 | Neema Sample | Female | 29 | 0700000002 | Maternity | true |
| P0003 | Baraka Example | Male | 36 | 0100000003 | Surgical | true |
| P0004 | Tunu Demo | Female | 8 | 0700000004 | Paediatrics | false |
| P0005 | Imani Sample | Male | 45 | 0100000005 | Surgical | true |

These are synthetic test records. Do not contact the listed numbers or imply they belong to actual patients.

Use additional temporary records for testing invalid inputs, deletion, offline functionality and boundary values.

Keep the database and screenshots consistent with the actual test sequence.

### 20. Testing and quality assurance

The assignment requires at least eight test cases.

For a more comprehensive submission, execute the following proposed test cases.

| Test ID | Test scenario | Expected result |
|---|---|---|
| T1 | Register a valid patient P0001 | Patient created successfully |
| T2 | Register P0001 again | Duplicate rejected; original unchanged |
| T3 | Enter invalid patient ID P12 | Validation error |
| T4 | Enter a name shorter than three characters | Validation error |
| T5 | Enter age 121 | Validation error |
| T6 | Enter an invalid phone number | Validation error |
| T7 | Search for an existing patient | Form populated correctly |
| T8 | Update phone, ward and admission status | Intended fields updated |
| T9 | Modify a patient from Firestore console | RecyclerView updates automatically |
| T10 | Search for a nonexistent patient | Patient not found message |
| T11 | Delete an existing patient | Document removed after confirmation |
| T12 | Cancel patient deletion | Patient remains unchanged |
| T13 | Submit without selecting gender | Validation error |
| T14 | Test ages 0 and 120 | Both accepted |
| T15 | Filter by ward | Only matching patients displayed |
| T16 | Enable admitted-only filter | Only admitted patients displayed |
| T17 | Combine ward and admission filters | Both conditions applied |
| T18 | Disable network and attempt registration | Actual offline behaviour documented |
| T19 | Restore network connectivity | Actual synchronization behaviour documented |
| T20 | Test invalid data using Rules Playground | Invalid writes rejected |

The final report test table must contain:

- Test ID.
- Feature being tested.
- Input or test procedure.
- Expected result.
- Actual observed result.
- Pass, Fail or Not Executed status.
- Screenshot or evidence reference where appropriate.

T2 must correspond to duplicate rejection.

T9 must correspond to real-time synchronization without tapping a button.

Do not mark any test as passed unless it was genuinely executed and the expected result was observed.

If a test fails, investigate the cause, correct the implementation where possible and retest.

If execution is blocked, mark the test as Not Executed and explain the reason.

### 21. Offline Firestore experiment

Perform the offline experiment required by report Question 4.

1. Open the application while connected to Firestore.
2. Disable the emulator's network connection.
3. Attempt to register a new fictitious patient using a previously unused ID.
4. Observe the actual application behaviour.
5. Inspect whether the patient appears locally.
6. Determine whether the operation is queued, rejected or retained by a custom pending-registration mechanism.
7. Restore network connectivity.
8. Observe whether synchronization occurs.
9. Confirm the final database state in the Firestore console.
10. Capture evidence of each meaningful stage.

Explain Firestore's Android offline persistence, local caching, pending writes and eventual synchronization.

Explain the distinction between ordinary Firestore writes and transactions, which cannot execute offline.

Do not claim that offline registration was successful if the implemented transaction rejected it.

If offline creation and strict duplicate protection require additional implementation, document the design and its limitations.

### 22. Screenshot evidence requirements

Screenshots are a critical component of this assignment.

Capture genuine screenshots from the running Android application, Android Studio and Firebase console.

Do not generate artificial screenshots, use another student's screenshots or create misleading mockups that appear to demonstrate successful execution.

Create a dedicated evidence directory.

Suggested screenshot organization:

```text
evidence/
├── 01_interface_sketch/
├── 02_project_setup/
├── 03_firebase_connection/
├── 04_create_patient/
├── 05_read_patient/
├── 06_update_patient/
├── 07_delete_patient/
├── 08_validation/
├── 09_realtime_sync/
├── 10_ward_filter/
├── 11_admission_filter/
├── 12_offline_testing/
└── 13_security_rules/
```

Capture evidence of:

1. Original interface sketch.
2. Completed Android application interface.
3. Firebase project overview.
4. Registered Android application.
5. Firestore database and patients collection.
6. Successful patient creation.
7. Matching Firestore document.
8. Duplicate patient ID rejection.
9. Successful patient search.
10. Matching Firestore document for the search.
11. Patient update before and after.
12. Matching updated Firestore document.
13. Delete confirmation dialog.
14. Successful patient deletion.
15. Firestore console showing the deletion.
16. Invalid input validation.
17. Real-time synchronization.
18. Ward filtering.
19. Admission filtering.
20. Offline registration experiment.
21. Restored connectivity and synchronization result.
22. Firestore security rules.
23. Rules Playground results.

The assignment explicitly requires each CRUD screenshot to appear beside its matching Firestore console view.

Therefore, prioritize paired screenshot arrangements in the report.

For every screenshot:

- Use clear and readable resolution.
- Maintain the original aspect ratio.
- Avoid excessive cropping.
- Remove irrelevant visual distractions where appropriate.
- Do not alter evidence to change the observed result.
- Ensure patient IDs and values match between the application and database.
- Use descriptive filenames.
- Use consistent figure numbering and captions.
- Avoid exposing unrelated personal information, credentials or secrets.

Suggested filename:

`T01_Create_P0001_Android.png`

`T01_Create_P0001_Firestore.png`

### 23. Lab report structure

Prepare a concise but comprehensive academic lab report.

Use the student's previous lab report formatting reference wherever available.

Study and reproduce its formatting conventions without copying another student's implementation or written content.

The report should follow this structure:

**Cover page**

Include:

- Assignment title.
- Student name.
- Registration number.
- Verified course details, where provided.
- Other institutional details only if available.

**1. Introduction**

Explain the Afya Bora Health Centre scenario and the problem with paper-based registers.

**2. Objectives**

Describe the main objectives of the Android application and Firestore integration.

**3. Tools and technologies**

Briefly explain Android Studio, Java, XML, Firebase Cloud Firestore, RecyclerView and the emulator.

**4. Task 1 — Interface design**

Include the original interface sketch, widget selection and completed application interface.

**5. Task 2 — Firebase connection**

Explain the actual Firebase project creation, Android registration, configuration and Firestore database setup.

**6. Task 3 — Create operation**

Explain input validation, duplicate prevention and successful patient registration.

Include paired Android and Firestore screenshots.

**7. Task 4 — Read operation**

Explain patient search, form population, RecyclerView and real-time listeners.

Include matching screenshot evidence.

**8. Task 5 — Update operation**

Explain the update procedure and preservation of unrelated fields.

Include before-and-after evidence.

**9. Task 6 — Delete operation**

Explain the confirmation dialog and successful removal of a patient.

Include matching screenshot evidence.

**10. Task 7 — Testing**

Include the completed test table with genuine actual results.

**11. Extension tasks**

Document ward filtering, admitted-only filtering and security rules.

Include screenshots of the working features.

**12. Lab report questions**

Reproduce all five original questions and provide clear, technically accurate answers.

**13. Challenges and solutions**

Describe only challenges genuinely encountered during implementation and how they were addressed.

**14. Conclusion**

Summarize the completed functionality, lessons learned and any remaining limitations.

**15. References**

Include genuine technical documentation consulted during development.

Do not include invented references or unnecessary theoretical material.

### 24. Answer the original lab report questions

Preserve the numbering and wording of the questions in the assignment.

**Question 1**

Explain why the Student class needs a public no-argument constructor and public getters and setters.

Explain Firestore object mapping, deserialization, serialization and JavaBean-style property access.

Relate the explanation to the Patient class used in this project.

Include the significance of isAdmitted() and setAdmitted().

**Question 2**

Test T2 refused to add a duplicate student. What would have happened if addStudent() had called set() without reading the document first? Explain the difference between set() and update().

Explain that set() can create a document or replace existing document data unless merge options are used.

Explain that update() modifies specified fields in an existing document and fails when the document does not exist.

Relate the explanation to duplicate patient ID protection and the actual addPatient() implementation.

Explain how a transaction helps prevent concurrent duplicate creation if used.

**Question 3**

In test T9 the list updated without tapping any button. Explain the mechanism that made this happen.

Explain Firestore snapshot listeners, database change notifications, updated query snapshots and RecyclerView adapter updates.

Relate the explanation to the actual T9 experiment.

**Question 4**

Turn off the emulator's network, add a student, then turn the network on again. Describe what happened and explain why.

Base the answer on the actual offline patient registration experiment.

Explain local caching, pending writes, synchronization and transaction limitations.

Do not invent experimental observations.

**Question 5**

Explain the risk of leaving the database in test mode. Write a security rule for the students collection that allows writes only when year is a number from 1 to 6.

Explain the risks of unrestricted access, unauthorized reads, unauthorized writes, deletion, data manipulation and privacy breaches.

Provide a valid Firestore rule for the original students collection question, using numeric type validation and the inclusive range 1–6 for create and update operations.

Explain how deletion is handled, since a deleted document has no new resource data to validate.

Additionally, provide the applicable patients collection security rules used in this project.

Clearly distinguish the original academic question from the clinic implementation.

### 25. Document formatting and presentation standards

The final report must be professionally formatted and consistent with the student's previous work.

Where a reference report is available, match its:

- Page size.
- Margins.
- Font family.
- Font sizes.
- Heading hierarchy.
- Line spacing.
- Paragraph spacing.
- Figure numbering.
- Screenshot dimensions.
- Caption positioning.
- Table styling.
- Page numbering.
- Overall arrangement.

Do not assume formatting details that cannot be verified from the reference.

If no reference is accessible, use a restrained academic layout with A4 pages, consistent margins, readable body text, clear numbered headings and appropriately sized figures.

Use paired screenshots for CRUD operations.

For example:

**Figure 6(a): Successful registration of patient P0001 in the Android application.**

**Figure 6(b): Corresponding P0001 document stored in Cloud Firestore.**

Place the screenshots side by side when readability permits.

Avoid placing a figure caption on a different page from its image.

Avoid excessive blank spaces, broken tables, orphan headings, inconsistent alignment and unnecessarily large screenshots.

Every screenshot must be accompanied by a brief explanation of what it demonstrates.

Use natural, clear academic language appropriate for an undergraduate student.

Avoid repetitive, generic or exaggerated statements.

Ensure the report describes the actual implemented system rather than a hypothetical system.

### 26. Code quality and academic originality

The implementation must be original to Joyline Njeri Wanjiru.

Use the supplied reference only for understanding the expected presentation and level of detail.

Do not copy another student's identity, source code wholesale, screenshots, database or written report.

Use meaningful comments to explain important Java concepts, including:

- Model classes.
- Constructors.
- Getters and setters.
- Input validation.
- Event listeners.
- Firestore document references.
- Asynchronous operations.
- Transactions.
- Snapshot listeners.
- RecyclerView adapters.
- ViewHolder patterns.
- Confirmation dialogs.

Avoid commenting every obvious line.

Ensure the student can explain the implementation during a practical demonstration.

Provide a short README containing instructions for opening, configuring, building and running the project.

### 27. Build and runtime verification

Before preparing the final submission:

1. Synchronize Gradle.
2. Resolve compilation errors.
3. Resolve dependency conflicts.
4. Check the Android manifest.
5. Confirm internet permissions are configured.
6. Build the debug application.
7. Install the application on an available emulator or authorized device.
8. Launch the application.
9. Check for runtime crashes.
10. Verify all seven input widgets.
11. Execute all CRUD operations.
12. Verify Firestore synchronization.
13. Verify duplicate protection.
14. Verify validation.
15. Verify bonus filters.
16. Execute the security rules tests.
17. Complete the offline experiment.
18. Review the actual test results.
19. Resolve defects and retest.
20. Verify the final report against the assignment.

Do not describe the project as fully functional solely because the source code was generated.

A successful build does not automatically establish successful runtime functionality.

### 28. Final submission deliverables

Prepare the following files:

**Mandatory deliverable 1 — Lab report**

`Joyline_Njeri_Wanjiru_C026-01-0761-2024_Clinic_Patient_Register_Report.pdf`

The PDF must contain the interface sketch, paired CRUD screenshots, completed test table and answers to all five report questions.

**Mandatory deliverable 2 — Android Studio project**

`Joyline_Njeri_Wanjiru_C026-01-0761-2024_Clinic_Patient_Register.zip`

Before creating the ZIP, execute Build → Clean Project or the appropriate equivalent Gradle clean command.

Include all source files, XML resources, required project configuration, Gradle wrapper files and relevant documentation.

Exclude unnecessary build outputs, Gradle caches, temporary files, machine-specific configuration and private credentials.

Verify that the ZIP extracts correctly and contains a complete Android Studio project.

A Git repository link may be used as an alternative if explicitly preferred by the student.

**Additional recommended deliverables**

- Editable Word version of the lab report.
- Organized screenshot evidence folder.
- Original interface sketch.
- Firestore security rules file.
- README with setup and execution instructions.
- Test results document.
- Debug APK, if successfully built and verified.

These additional deliverables are useful but must not replace the two compulsory submission items.

### 29. Final quality-control checklist

Before declaring the assignment complete, verify the following:

- Correct student name and registration number.
- Original project identity.
- Java-based Android implementation.
- Correct Firebase configuration.
- Correct patients collection.
- Patient ID used as document ID.
- Correct field names and data types.
- All mandatory widgets.
- Complete input validation.
- Duplicate patient prevention.
- Working Create operation.
- Working Read operation.
- Working Update operation.
- Working Delete operation.
- Delete confirmation dialog.
- Working RecyclerView.
- Real-time synchronization.
- Ward filtering.
- Admission filtering.
- Security rules.
- Rules Playground testing.
- Offline experiment.
- Genuine test results.
- Original interface sketch.
- Paired CRUD screenshots.
- All five report questions answered.
- Professional report formatting.
- Cleaned and complete Android Studio project.
- Valid PDF and ZIP files.
- No fabricated evidence.
- No real patient information.
- No exposed private credentials.

### 30. Execution methodology

Execute the work in the following phases:

Phase 1: Assignment analysis and environment inspection.

Phase 2: Interface sketch and project initialization.

Phase 3: Firebase configuration and database setup.

Phase 4: Patient model, validation and interface implementation.

Phase 5: CRUD operations.

Phase 6: RecyclerView and real-time synchronization.

Phase 7: Bonus features and security rules.

Phase 8: Build, runtime testing and debugging.

Phase 9: Genuine screenshot collection.

Phase 10: Lab report preparation and formatting.

Phase 11: Final quality assurance and submission packaging.

Proceed autonomously wherever possible.

Do not stop after producing an implementation plan.

Only request student intervention when an essential dependency cannot be completed without account access, authorization, missing reference material or unavailable development tools.

If a blocker occurs, continue with all independent tasks that can still be completed.

Do not fabricate completion of blocked tasks.

### 31. Final completion report

After completing the implementation, provide a concise final summary containing:

- Project location.
- Firebase project name and actual project ID.
- Implemented mandatory features.
- Implemented bonus features.
- Build status.
- Runtime verification status.
- Number of tests executed.
- Number of passed tests.
- Number of failed tests.
- Number of unexecuted tests.
- Screenshot evidence location.
- Lab report location.
- Android project ZIP location.
- Remaining limitations or required student actions.

The assignment states a submission deadline of 8 December 2026 and the submission email address Murangi.ict@gmail.com.

The stated deadline has passed. Flag this for the student to confirm late-submission arrangements.

Prepare the submission files but do not send an email, publish a repository or submit the assignment without the student's explicit authorization.

The final goal is a functional, original, thoroughly tested and professionally documented Clinic Patient Register that satisfies the assignment requirements and can be confidently demonstrated and explained by Joyline Njeri Wanjiru.