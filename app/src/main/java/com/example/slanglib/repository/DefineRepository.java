package com.example.slanglib.repository;

import com.example.slanglib.api.ApiClient;
import com.example.slanglib.api.DefineApiService;
import com.example.slanglib.model.DefineErrorBody;
import com.example.slanglib.model.DefineResponse;
import com.google.gson.Gson;
import java.io.IOException;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DefineRepository {
    private final DefineApiService apiService;
    private final Gson gson = new Gson();

    public interface DefinitionCallback {
        void onSuccess(DefineResponse data);
        void onError(int httpStatus, String message);
    }

    public DefineRepository(String baseUrl) {
        this.apiService = ApiClient.getService(baseUrl);
    }

    public void searchTerm(String term, DefinitionCallback callback) {
        String cleaned = term == null ? "" : term.trim();
        if (cleaned.isEmpty()) {
            callback.onError(400, "parameter 'term' is required");
            return;
        }

        apiService.getDefinition(cleaned).enqueue(new Callback<DefineResponse>() {
            @Override
            public void onResponse(Call<DefineResponse> call, Response<DefineResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                    return;
                }

                String errorMessage = "HTTP " + response.code() + " " + response.message();
                if (response.errorBody() != null) {
                    try {
                        String raw = response.errorBody().string();
                        DefineErrorBody parsed = gson.fromJson(raw, DefineErrorBody.class);
                        if (parsed != null && parsed.error != null && !parsed.error.isEmpty()) {
                            errorMessage = parsed.error;
                        }
                    } catch (Exception ignored) {
                        // Pakai pesan HTTP default jika body bukan JSON
                    }
                }
                callback.onError(response.code(), errorMessage);
            }

            @Override
            public void onFailure(Call<DefineResponse> call, Throwable t) {
                String message = (t instanceof IOException)
                        ? "Gagal terhubung ke server API: " + t.getMessage()
                        : "Terjadi kesalahan: " + t.getMessage();
                callback.onError(-1, message);
            }
        });
    }
}