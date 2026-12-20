package com.example.slanglib;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    private TextView tvUserName, tvSavedCount;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvUserName = view.findViewById(R.id.tv_user_name);
        tvSavedCount = view.findViewById(R.id.tv_saved_count);
        LinearLayout btnEditProfile = view.findViewById(R.id.btn_edit_profile);
        LinearLayout btnLogout = view.findViewById(R.id.btn_logout);
        TextView btnAboutApp = view.findViewById(R.id.btn_about_app);

        btnEditProfile.setOnClickListener(v -> showEditNameDialog());

        btnLogout.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Log Out")
                    .setMessage("Yakin ingin keluar dari akun ini?")
                    .setPositiveButton("Ya, Keluar", (dialog, which) ->
                            Toast.makeText(getContext(), "Log Out berhasil", Toast.LENGTH_SHORT).show())
                    .setNegativeButton("Batal", null)
                    .show();
        });

        // Dialog Info Aplikasi
        btnAboutApp.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Tentang Slang Vault")
                    .setMessage("Aplikasi kamus saku internet slang untuk menangkap kata-kata gaul di obrolan sehari-hari.\n\nVersi 1.0")
                    .setPositiveButton("Tutup", null)
                    .show();
        });

    }

    private void showEditNameDialog() {
        EditText input = new EditText(requireContext());
        input.setText(tvUserName.getText().toString());
        input.setSelection(input.getText().length());

        new AlertDialog.Builder(requireContext())
                .setTitle("Edit Profile")
                .setView(input)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    String newName = input.getText().toString().trim();
                    if (!newName.isEmpty()) {
                        tvUserName.setText(newName);
                    }
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}