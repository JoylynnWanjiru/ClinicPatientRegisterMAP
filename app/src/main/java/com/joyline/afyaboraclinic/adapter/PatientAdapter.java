package com.joyline.afyaboraclinic.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.joyline.afyaboraclinic.R;
import com.joyline.afyaboraclinic.model.Patient;
import java.util.ArrayList;
import java.util.List;

public class PatientAdapter extends RecyclerView.Adapter<PatientAdapter.PatientViewHolder> {
    public interface OnPatientClickListener { void onPatientClick(Patient patient); }
    private final List<Patient> patients = new ArrayList<>(); private final OnPatientClickListener listener;
    public PatientAdapter(OnPatientClickListener listener){this.listener=listener;}
    public void setPatients(List<Patient> values){patients.clear(); if(values!=null)patients.addAll(values); notifyDataSetChanged();}
    @NonNull @Override public PatientViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewType){return new PatientViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_patient,parent,false));}
    @Override public void onBindViewHolder(@NonNull PatientViewHolder h,int position){Patient p=patients.get(position); h.name.setText(p.getFullName()); h.id.setText(p.getPatientId()); h.details.setText(p.getGender()+"  •  Age "+p.getAge()+"  •  "+p.getPhone()+"\nWard: "+p.getWard()); h.status.setText(p.isAdmitted()?"ADMITTED":"Not admitted"); h.status.setTextColor(Color.parseColor(p.isAdmitted()?"#2E7D32":"#607D8B")); h.itemView.setOnClickListener(v->listener.onPatientClick(p));}
    @Override public int getItemCount(){return patients.size();}
    static class PatientViewHolder extends RecyclerView.ViewHolder{TextView name,id,details,status; PatientViewHolder(View v){super(v);name=v.findViewById(R.id.tvPatientName);id=v.findViewById(R.id.tvPatientId);details=v.findViewById(R.id.tvPatientDetails);status=v.findViewById(R.id.tvPatientStatus);}}
}
