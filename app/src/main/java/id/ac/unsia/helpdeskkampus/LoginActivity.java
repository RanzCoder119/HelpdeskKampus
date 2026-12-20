package id.ac.unsia.helpdeskkampus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "extra_username";
    public static final String EXTRA_STATUS = "extra_status";

    private EditText etUsername, etPassword;
    private Spinner spStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        spStatus = findViewById(R.id.sp_status);
        Button btnLogin = findViewById(R.id.btn_login);
        Button btnReset = findViewById(R.id.btn_reset);
        TextView tvToRegister = findViewById(R.id.tv_to_register);

        // Spinner status: 2 item (Admin dan User) + petunjuk "Pilih status"
        FormHelper.pasangSpinnerStatus(this, spStatus);
        FormHelper.pasangTombolMata(etPassword, (ImageView) findViewById(R.id.iv_toggle_password));

        btnLogin.setOnClickListener(v -> prosesLogin());
        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
            etUsername.requestFocus();
        });

        tvToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void prosesLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String status = FormHelper.ambilStatus(spStatus); // null jika belum dipilih

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username dan password wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (status == null) {
            Toast.makeText(this, "Pilih status terlebih dahulu!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isValidAdmin = status.equals("Admin")
                && username.equalsIgnoreCase("admin")
                && password.equals("admin123");

        boolean isValidUser = status.equals("User")
                && username.equalsIgnoreCase("mahasiswa")
                && password.equals("user123");

        if (isValidAdmin || isValidUser) {
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.putExtra(EXTRA_USERNAME, isValidAdmin ? "Admin Helpdesk" : "Ranu Ratmaja");
            intent.putExtra(EXTRA_STATUS, status);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this,
                    "Username, password, atau status tidak cocok!",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
