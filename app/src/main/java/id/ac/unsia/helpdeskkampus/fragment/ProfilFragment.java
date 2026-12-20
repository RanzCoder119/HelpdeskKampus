package id.ac.unsia.helpdeskkampus.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import id.ac.unsia.helpdeskkampus.R;

public class ProfilFragment extends Fragment {

    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    public static ProfilFragment newInstance(String username, String status) {
        ProfilFragment fragment = new ProfilFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profil, container, false);

        String username = getArguments() != null ? getArguments().getString(ARG_USERNAME, "-") : "-";
        String status = getArguments() != null ? getArguments().getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = status.equalsIgnoreCase("Admin");

        TextView tvUsername = view.findViewById(R.id.tv_profil_username);
        TextView tvStatus = view.findViewById(R.id.tv_profil_status);
        TextView tvHakAkses = view.findViewById(R.id.tv_profil_hak_akses);

        tvUsername.setText(username);
        tvStatus.setText("Status: " + status);
        // Tint badge status sesuai role (dipertahankan sudut membulatnya)
        tvStatus.getBackground().mutate().setTint(androidx.core.content.ContextCompat.getColor(
                requireContext(), isAdmin ? R.color.badge_admin_bg : R.color.badge_user_bg));
        tvStatus.setTextColor(androidx.core.content.ContextCompat.getColor(
                requireContext(), isAdmin ? R.color.badge_admin_text : R.color.badge_user_text));
        tvHakAkses.setText(isAdmin
                ? "Hak Akses: Penuh (Beranda 6 fitur, Semua Tiket & Panel Kelola, Profil)"
                : "Hak Akses: Terbatas (Beranda 3 fitur umum, Tiket milik sendiri, Profil)");

        return view;
    }
}
