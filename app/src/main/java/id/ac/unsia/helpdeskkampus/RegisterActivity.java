package id.ac.unsia.helpdeskkampus;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etUsername = findViewById(R.id.et_reg_username);
        EditText etPassword = findViewById(R.id.et_reg_password);
        Spinner spStatus = findViewById(R.id.sp_reg_status);
        Button btnRegister = findViewById(R.id.btn_register);
        Button btnReset = findViewById(R.id.btn_reg_reset);
        TextView tvToLogin = findViewById(R.id.tv_to_login);

        FormHelper.pasangSpinnerStatus(this, spStatus);
        FormHelper.pasangTombolMata(etPassword, (ImageView) findViewById(R.id.iv_toggle_password));

        // Sesuai instruksi tugas: tombol Register tidak memiliki aksi apapun saat diklik
        btnRegister.setOnClickListener(v -> {
            // Sengaja dikosongkan
        });

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
            etUsername.requestFocus();
        });

        // Kembali ke LoginActivity. LoginActivity masih ada di back stack (dibuka dari sana),
        // jadi cukup finish() agar tidak terbentuk dua halaman Login yang menumpuk.
        tvToLogin.setOnClickListener(v -> finish());
    }
}
