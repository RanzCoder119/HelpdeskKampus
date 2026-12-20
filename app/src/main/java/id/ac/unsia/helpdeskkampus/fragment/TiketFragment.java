package id.ac.unsia.helpdeskkampus.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import id.ac.unsia.helpdeskkampus.R;

public class TiketFragment extends Fragment {

    private static final String ARG_STATUS = "arg_status";

    public static TiketFragment newInstance(String status) {
        TiketFragment fragment = new TiketFragment();
        Bundle args = new Bundle();
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tiket, container, false);

        String status = getArguments() != null ? getArguments().getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = status.equalsIgnoreCase("Admin");

        TextView tvSubtitle = view.findViewById(R.id.tv_tiket_subtitle);
        TextView tvAdminOnly = view.findViewById(R.id.tv_tiket_admin_only);
        Button btnKelola = view.findViewById(R.id.btn_kelola_semua_tiket);

        if (isAdmin) {
            tvSubtitle.setText("Menampilkan seluruh tiket kampus (Akses Admin).");
            tvAdminOnly.setVisibility(View.VISIBLE);
            btnKelola.setVisibility(View.VISIBLE);
            btnKelola.setOnClickListener(v ->
                    Toast.makeText(getContext(), "Mode Admin: Membuka panel kelola semua tiket", Toast.LENGTH_SHORT).show());
        } else {
            tvSubtitle.setText("Menampilkan tiket milik Anda saja (Akses User).");
            tvAdminOnly.setVisibility(View.GONE);
            btnKelola.setVisibility(View.GONE);
        }

        return view;
    }
}
