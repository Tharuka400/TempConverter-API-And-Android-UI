package com.example.myapplication1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView textEmail;
    private EditText textNic;
    private Button btnSendSms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Binding / Linking views with UI IDs
        textEmail = (TextView) findViewById(R.id.Email);
        textNic = (EditText) findViewById(R.id.Nic);
        btnSendSms = (Button) findViewById(R.id.Send_btn);

        // Button click test
        btnSendSms.setOnClickListener(v -> {
            String nicValue = textNic.getText().toString().trim();
            if (nicValue.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter your NIC number", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "SMS Sent for NIC: " + nicValue, Toast.LENGTH_SHORT).show();
            }
        });
    }
}