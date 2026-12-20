package id.ac.unsia.helpdeskkampus;

import android.content.Context;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/**
 * Fungsi bantu untuk form Login dan Register:
 * 1. Spinner status dengan 2 item (Admin, User) + teks petunjuk "Pilih status".
 * 2. Tombol mata untuk menampilkan/menyembunyikan password.
 */
public final class FormHelper {

    private FormHelper() { }

    /** Memasang adapter ke Spinner. Posisi 0 hanya petunjuk; item pilihan tetap 2: Admin dan User. */
    public static void pasangSpinnerStatus(Context context, Spinner spinner) {
        final String[] items = context.getResources().getStringArray(R.array.status_array);
        final String hint = context.getString(R.string.hint_status);
        final int padding = (int) (16 * context.getResources().getDisplayMetrics().density);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(context, R.layout.item_spinner_status) {
            @Override
            public int getCount() {
                return items.length + 1; // 1 petunjuk + 2 item
            }

            @Nullable
            @Override
            public String getItem(int position) {
                return position == 0 ? hint : items[position - 1];
            }

            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                TextView tv = (TextView) super.getView(position, convertView, parent);
                tv.setTextColor(ContextCompat.getColor(getContext(),
                        position == 0 ? R.color.hint_gray : R.color.text_primary));
                return tv;
            }

            @Override
            public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (position == 0) {
                    // Petunjuk tidak muncul di daftar pilihan
                    TextView kosong = new TextView(getContext());
                    kosong.setHeight(0);
                    kosong.setVisibility(View.GONE);
                    return kosong;
                }
                TextView tv = (TextView) super.getView(position, null, parent);
                tv.setPadding(padding, 0, padding, 0);
                return tv;
            }
        };
        spinner.setAdapter(adapter);
        spinner.setSelection(0);
    }

    /** Mengembalikan "Admin" / "User", atau null jika pengguna belum memilih status. */
    @Nullable
    public static String ambilStatus(Spinner spinner) {
        int posisi = spinner.getSelectedItemPosition();
        if (posisi <= 0) return null;
        String[] items = spinner.getContext().getResources().getStringArray(R.array.status_array);
        return items[posisi - 1];
    }

    /** Ikon mata: klik untuk menampilkan/menyembunyikan isi kolom password. */
    public static void pasangTombolMata(final EditText kolomPassword, final ImageView ikonMata) {
        final boolean[] tampil = {false};
        ikonMata.setOnClickListener(v -> {
            tampil[0] = !tampil[0];
            kolomPassword.setTransformationMethod(tampil[0]
                    ? HideReturnsTransformationMethod.getInstance()
                    : PasswordTransformationMethod.getInstance());
            kolomPassword.setSelection(kolomPassword.getText().length());
            ikonMata.setImageResource(tampil[0] ? R.drawable.ic_eye_off : R.drawable.ic_eye);
        });
    }
}
