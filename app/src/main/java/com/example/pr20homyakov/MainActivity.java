package com.example.pr20homyakov;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    EditText edName, edSurname, edAge, edEmail, edPhone, edCity;
    Button btnSave, btnRead;
    TextView tvResult;

    private DatabaseReference myDataBase;
    final String USER_KEY = "User";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edName = findViewById(R.id.edName);
        edSurname = findViewById(R.id.edSurname);
        edAge = findViewById(R.id.edAge);
        edEmail = findViewById(R.id.edEmail);
        edPhone = findViewById(R.id.edPhone);
        edCity = findViewById(R.id.edCity);

        btnSave = findViewById(R.id.btnSave);
        btnRead = findViewById(R.id.btnRead);
        tvResult = findViewById(R.id.tvResult);

        myDataBase = FirebaseDatabase.getInstance().getReference(USER_KEY);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveUser();
            }
        });

        btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                readUsers();
            }
        });
    }

    private void saveUser() {
        String name = edName.getText().toString();
        String surname = edSurname.getText().toString();
        String age = edAge.getText().toString();
        String email = edEmail.getText().toString();
        String phone = edPhone.getText().toString();
        String city = edCity.getText().toString();

        User newUser = new User(name, surname, age, email, phone, city);

        myDataBase.push().setValue(newUser);

        Toast.makeText(this, "Данные сохранены", Toast.LENGTH_SHORT).show();
    }

    private void readUsers() {
        myDataBase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                StringBuilder result = new StringBuilder();

                for (DataSnapshot ds : snapshot.getChildren()) {
                    User user = ds.getValue(User.class);

                    if (user != null) {
                        result.append("Имя: ").append(user.name).append("\n");
                        result.append("Фамилия: ").append(user.surname).append("\n");
                        result.append("Возраст: ").append(user.age).append("\n");
                        result.append("Email: ").append(user.email).append("\n");
                        result.append("Телефон: ").append(user.phone).append("\n");
                        result.append("Город: ").append(user.city).append("\n\n");
                    }
                }

                tvResult.setText(result.toString());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this, "Ошибка чтения данных", Toast.LENGTH_SHORT).show();
            }
        });
    }
}