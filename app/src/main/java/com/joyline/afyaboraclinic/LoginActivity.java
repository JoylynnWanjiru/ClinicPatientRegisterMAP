package com.joyline.afyaboraclinic;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {
    private EditText email,password; private TextInputLayout emailLayout,passwordLayout; private TextView message; private FirebaseAuth auth;
    @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_login);auth=FirebaseAuth.getInstance();email=findViewById(R.id.etEmail);password=findViewById(R.id.etPassword);emailLayout=findViewById(R.id.tilEmail);passwordLayout=findViewById(R.id.tilPassword);message=findViewById(R.id.tvAuthMessage);findViewById(R.id.btnSignIn).setOnClickListener(v->signIn());findViewById(R.id.btnCreateAccount).setOnClickListener(v->createAccount());}
    @Override protected void onStart(){super.onStart();if(auth.getCurrentUser()!=null)openRegister();}
    private boolean validInput(){emailLayout.setError(null);passwordLayout.setError(null);String e=email.getText().toString().trim();String p=password.getText().toString();if(!Patterns.EMAIL_ADDRESS.matcher(e).matches()){emailLayout.setError("Enter a valid email address.");return false;}if(p.length()<6){passwordLayout.setError("Password must contain at least 6 characters.");return false;}return true;}
    private void signIn(){if(!validInput())return;auth.signInWithEmailAndPassword(email.getText().toString().trim(),password.getText().toString()).addOnSuccessListener(r->openRegister()).addOnFailureListener(e->message.setText("Sign-in failed: "+e.getMessage()));}
    private void createAccount(){if(!validInput())return;auth.createUserWithEmailAndPassword(email.getText().toString().trim(),password.getText().toString()).addOnSuccessListener(r->{message.setText("Account created.");openRegister();}).addOnFailureListener(e->message.setText("Account creation failed: "+e.getMessage()));}
    private void openRegister(){startActivity(new Intent(this,MainActivity.class));finish();}
}
