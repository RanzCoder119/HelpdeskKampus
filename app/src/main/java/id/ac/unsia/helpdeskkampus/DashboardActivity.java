package id.ac.unsia.helpdeskkampus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import id.ac.unsia.helpdeskkampus.fragment.BerandaFragment;
import id.ac.unsia.helpdeskkampus.fragment.ProfilFragment;
import id.ac.unsia.helpdeskkampus.fragment.TiketFragment;

public class DashboardActivity extends AppCompatActivity {

    private String username;
    private String status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Ambil data dari LoginActivity (dikirim lewat Intent extras)
        username = getIntent().getStringExtra(LoginActivity.EXTRA_USERNAME);
        status = getIntent().getStringExtra(LoginActivity.EXTRA_STATUS);
        if (username == null) username = "Pengguna";
        if (status == null) status = "User";
        boolean isAdmin = status.equalsIgnoreCase("Admin");

        // Nama pengguna & status selalu tampil di bagian atas Dashboard (semua tab)
        TextView tvNama = findViewById(R.id.tv_dashboard_nama);
        TextView tvStatus = findViewById(R.id.tv_dashboard_status);
        tvNama.setText(username);
        tvStatus.setText(status);
        // Tint pill badge sesuai status (dipertahankan sudut membulatnya)
        tvStatus.getBackground().mutate().setTint(ContextCompat.getColor(this,
                isAdmin ? R.color.badge_admin_bg : R.color.badge_user_bg));
        tvStatus.setTextColor(ContextCompat.getColor(this,
                isAdmin ? R.color.badge_admin_text : R.color.badge_user_text));

        Button btnLogout = findViewById(R.id.btn_logout);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        // Tampilkan Fragment awal (Beranda). Saat layar diputar, Fragment dipulihkan otomatis.
        if (savedInstanceState == null) {
            muatFragment(BerandaFragment.newInstance(username, status));
        }

        // 3 menu bawah (Bottom Navigation) -> masing-masing memuat 1 Fragment
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.menu_beranda) {
                muatFragment(BerandaFragment.newInstance(username, status));
                return true;
            } else if (id == R.id.menu_tiket) {
                muatFragment(TiketFragment.newInstance(status));
                return true;
            } else if (id == R.id.menu_profil) {
                muatFragment(ProfilFragment.newInstance(username, status));
                return true;
            }
            return false;
        });
        // Menekan menu yang sedang aktif tidak perlu memuat ulang Fragment
        bottomNav.setOnItemReselectedListener(item -> { });

        btnLogout.setOnClickListener(v -> tampilkanKonfirmasiLogout());
    }

    private void muatFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void tampilkanKonfirmasiLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Logout")
                .setMessage("Apakah Anda yakin ingin keluar dan kembali ke halaman Login?")
                .setPositiveButton("Ya, Logout", (dialog, which) -> {
                    Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                    // Hapus seluruh back stack agar tombol Back tidak kembali ke Dashboard
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
