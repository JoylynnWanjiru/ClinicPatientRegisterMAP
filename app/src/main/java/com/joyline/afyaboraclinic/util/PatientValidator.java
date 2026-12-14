package com.joyline.afyaboraclinic.util;

import android.text.TextUtils;
import com.joyline.afyaboraclinic.model.Patient;
import java.util.Arrays;
import java.util.List;

public final class PatientValidator {
    public static final List<String> WARDS = Arrays.asList("Outpatient", "Maternity", "Paediatrics", "Surgical");
    private PatientValidator() { }
    public static String validate(Patient p) {
        if (p == null || p.getPatientId() == null || !p.getPatientId().matches("^P[0-9]{4}$")) return "Patient ID must follow P0000 format.";
        if (TextUtils.isEmpty(p.getFullName()) || p.getFullName().trim().length() < 3) return "Full name must contain at least 3 characters.";
        if (!("Female".equals(p.getGender()) || "Male".equals(p.getGender()))) return "Select Female or Male.";
        if (p.getAge() < 0 || p.getAge() > 120) return "Age must be between 0 and 120.";
        if (p.getPhone() == null || !p.getPhone().matches("^(07|01)[0-9]{8}$")) return "Phone must be 10 digits starting with 07 or 01.";
        if (!WARDS.contains(p.getWard())) return "Select a valid ward.";
        return null;
    }
}
