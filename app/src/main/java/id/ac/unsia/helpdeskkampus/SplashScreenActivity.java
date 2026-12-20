package id.ac.unsia.helpdeskkampus;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class SplashScreenActivity extends AppCompatActivity {

    private static final long SPLASH_DURATION_MS = 3000; // 3 detik

    private final Handler handler = new Handler(Looper.getMainLooper());

    // Setelah 3 detik, pindah otomatis ke LoginActivity
    private final Runnable keLogin = () -> {
        startActivity(new Intent(SplashScreenActivity.this, LoginActivity.class));
        finish(); // Splash dihapus dari back stack agar tidak muncul lagi saat tombol Back ditekan
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        handler.postDelayed(keLogin, SPLASH_DURATION_MS);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Jika pengguna menutup aplikasi sebelum 3 detik, batalkan perpindahan ke Login
        handler.removeCallbacks(keLogin);
    }
}
