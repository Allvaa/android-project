package com.example.slanglib;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.slanglib.db.DatabaseHelper;
import com.example.slanglib.model.DefineResponse;
import com.example.slanglib.model.DefinitionItem;
import com.example.slanglib.repository.DefineRepository;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ItemViewModel viewModel;
    private static final String BASE_URL = "https://maksut-api.vercel.app/";
    private EditText etTerm;
    private Button btnSearch;
    private TextView tvResult;
    private DefineRepository repository;
    private DatabaseHelper dbHelper;
    private List<WordItem> savedWords = new ArrayList<>();
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setLogo(R.drawable.logoslangvault );
            getSupportActionBar().setDisplayUseLogoEnabled(true);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        repository = new DefineRepository(BASE_URL);
        dbHelper = new DatabaseHelper(this);

        viewModel = new ViewModelProvider(this).get(ItemViewModel.class);
        viewModel.set(dbHelper.all());

        Fragment homeFragment = new HomeFragment(repository, dbHelper);
        Fragment savedFragment = new SavedFragment();
        Fragment profileFragment = new ProfileFragment();

        setCurrentFragment(homeFragment);

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if(itemId == R.id.home){
                setCurrentFragment(homeFragment);
                return true;
            }else if(itemId == R.id.saved) {
                setCurrentFragment(savedFragment);
                return true;
            }else if(itemId == R.id.profile){
                setCurrentFragment(profileFragment);
                return true;
            }
            return false;
        });
    }

    private void performSearch() {
        String term = etTerm.getText().toString();
        btnSearch.setEnabled(false);
        tvResult.setText("Mencari...");

        repository.searchTerm(term, new DefineRepository.DefinitionCallback() {
            @Override
            public void onSuccess(DefineResponse data) {
                if (isFinishing() || isDestroyed()) return;
                btnSearch.setEnabled(true);

                if (data.results == null || data.results.isEmpty()) {
                    tvResult.setText("Tidak ada definisi untuk \"" + data.term + "\".");
                    return;
                }

                StringBuilder sb = new StringBuilder();
                for (DefinitionItem item : data.results) {
                    if (item.flagged) {
                        sb.append("[FLAGGED] (").append(item.source).append(") ")
                                .append(item.term).append("\n\n");
                        continue;
                    }

                    sb.append("[").append(item.source).append("] ").append(item.term);
                    if (item.partOfSpeech != null) {
                        sb.append(" (").append(item.partOfSpeech).append(")");
                    }
                    sb.append("\nDefinisi: ").append(item.definition).append("\n");

                    if (item.example != null) {
                        sb.append("Contoh: ").append(item.example).append("\n");
                    }
                    if (item.sourceUrl != null) {
                        sb.append("Sumber: ").append(item.sourceUrl).append("\n");
                    }
                    sb.append("\n");
                }

                tvResult.setText(sb.toString().trim());
            }

            @Override
            public void onError(int httpStatus, String message) {
                if (isFinishing() || isDestroyed()) return;
                btnSearch.setEnabled(true);
                tvResult.setText("Error (" + httpStatus + "): " + message);
            }
        });
    }

    private void setCurrentFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, fragment).commit();
    }

    public void openSavedTab() {
        bottomNavigationView.setSelectedItemId(R.id.saved);
    }
}