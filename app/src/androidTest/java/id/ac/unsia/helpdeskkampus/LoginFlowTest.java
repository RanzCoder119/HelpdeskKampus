package id.ac.unsia.helpdeskkampus;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;

import androidx.test.espresso.matcher.ViewMatchers.Visibility;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Uji UI otomatis (Espresso) — materi Pertemuan 07 "Testing your UI".
 * Jalankan: klik kanan file ini di Android Studio -> Run 'LoginFlowTest'
 * (emulator / HP harus tersambung).
 */
@RunWith(AndroidJUnit4.class)
public class LoginFlowTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> rule =
            new ActivityScenarioRule<>(LoginActivity.class);

    private void pilihStatus(String status) {
        onView(withId(R.id.sp_status)).perform(click());
        onData(allOf(is(instanceOf(String.class)), is(status))).perform(click());
    }

    private void isiLogin(String username, String password, String status) {
        onView(withId(R.id.et_username)).perform(typeText(username), closeSoftKeyboard());
        onView(withId(R.id.et_password)).perform(typeText(password), closeSoftKeyboard());
        pilihStatus(status);
        onView(withId(R.id.btn_login)).perform(click());
    }

    @Test
    public void loginAdmin_menampilkanNamaDanStatusDiDashboard() {
        isiLogin("admin", "admin123", "Admin");
        onView(withId(R.id.tv_dashboard_nama)).check(matches(withText("Admin Helpdesk")));
        onView(withId(R.id.tv_dashboard_status)).check(matches(withText("Admin")));
        onView(withId(R.id.layout_admin_features)).check(matches(withEffectiveVisibility(Visibility.VISIBLE)));
    }

    @Test
    public void loginUser_fiturAdminDisembunyikan() {
        isiLogin("mahasiswa", "user123", "User");
        onView(withId(R.id.tv_dashboard_nama)).check(matches(withText("Ranu Ratmaja")));
        onView(withId(R.id.tv_dashboard_status)).check(matches(withText("User")));
        onView(withId(R.id.tv_user_restriction_note)).check(matches(withEffectiveVisibility(Visibility.VISIBLE)));
    }

    @Test
    public void statusSalah_tetapDiHalamanLogin() {
        // Kredensial admin tetapi Spinner memilih "User" -> ditolak
        isiLogin("admin", "admin123", "User");
        onView(withId(R.id.btn_login)).check(matches(isDisplayed()));
    }

    @Test
    public void tanpaMemilihStatus_ditolak() {
        // Status dibiarkan "Pilih status" -> tetap di halaman Login
        onView(withId(R.id.et_username)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.et_password)).perform(typeText("admin123"), closeSoftKeyboard());
        onView(withId(R.id.btn_login)).perform(click());
        onView(withId(R.id.btn_login)).check(matches(isDisplayed()));
    }

    @Test
    public void tombolRegister_tidakMelakukanApaPun() {
        onView(withId(R.id.tv_to_register)).perform(click());
        onView(withId(R.id.btn_register)).perform(click());
        // Masih di halaman Register setelah tombol diklik
        onView(withId(R.id.btn_register)).check(matches(isDisplayed()));
    }
}
