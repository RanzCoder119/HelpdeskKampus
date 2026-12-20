package id.ac.unsia.helpdeskkampus.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import id.ac.unsia.helpdeskkampus.R;

public class BerandaFragment extends Fragment {

    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    public static BerandaFragment newInstance(String username, String status) {
        BerandaFragment fragment = new BerandaFragment();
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
        View view = inflater.inflate(R.layout.fragment_beranda, container, false);

        String username = getArguments() != null ? getArguments().getString(ARG_USERNAME, "-") : "-";
        String status = getArguments() != null ? getArguments().getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = status.equalsIgnoreCase("Admin");

        TextView tvWelcomeName = view.findViewById(R.id.tv_welcome_name);
        TextView tvUserStatus = view.findViewById(R.id.tv_user_status);
        TextView tvAccessBadge = view.findViewById(R.id.tv_access_badge);
        TextView tvAccessInfo = view.findViewById(R.id.tv_access_info);
        LinearLayout layoutAdminFeatures = view.findViewById(R.id.layout_admin_features);
        TextView tvRestrictionNote = view.findViewById(R.id.tv_user_restriction_note);

        tvWelcomeName.setText(username);
        tvUserStatus.setText("Status Anda: " + status);

        if (isAdmin) {
            tvAccessBadge.setText("Akses Penuh");
            tvAccessBadge.getBackground().mutate().setTint(ContextCompat.getColor(requireContext(), R.color.badge_admin_bg));
            tvAccessBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.badge_admin_text));
            tvAccessInfo.setText("Sebagai Admin, Anda dapat mengakses semua fitur pengelolaan tiket, pengguna, laporan SLA, dan pengaturan.");
            layoutAdminFeatures.setVisibility(View.VISIBLE);
            tvRestrictionNote.setVisibility(View.GONE);
        } else {
            tvAccessBadge.setText("Akses Terbatas");
            tvAccessBadge.getBackground().mutate().setTint(ContextCompat.getColor(requireContext(), R.color.badge_user_bg));
            tvAccessBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.badge_user_text));
            tvAccessInfo.setText("Sebagai User, Anda hanya dapat mengakses fitur Buat Tiket, Status Tiket, dan Bantuan.");
            layoutAdminFeatures.setVisibility(View.GONE);
            tvRestrictionNote.setVisibility(View.VISIBLE);
        }

        // Listener tombol fitur umum
        view.findViewById(R.id.btn_fitur_buat_tiket).setOnClickListener(v -> showToast("Membuka fitur Buat Tiket"));
        view.findViewById(R.id.btn_fitur_status_tiket).setOnClickListener(v -> showToast("Membuka fitur Status Tiket"));
        view.findViewById(R.id.btn_fitur_bantuan).setOnClickListener(v -> showToast("Membuka panduan Bantuan"));

        // Listener tombol khusus Admin
        Button btnKelolaUser = view.findViewById(R.id.btn_fitur_kelola_user);
        Button btnLaporanSla = view.findViewById(R.id.btn_fitur_laporan_sla);
        Button btnPengaturan = view.findViewById(R.id.btn_fitur_pengaturan);

        btnKelolaUser.setOnClickListener(v -> showToast("Admin: Kelola Pengguna"));
        btnLaporanSla.setOnClickListener(v -> showToast("Admin: Laporan SLA Tiket"));
        btnPengaturan.setOnClickListener(v -> showToast("Admin: Pengaturan Sistem"));

        return view;
    }

    private void showToast(String pesan) {
        Toast.makeText(getContext(), pesan, Toast.LENGTH_SHORT).show();
    }
}
