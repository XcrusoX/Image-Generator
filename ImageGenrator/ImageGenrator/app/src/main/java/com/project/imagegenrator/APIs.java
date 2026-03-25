package com.project.imagegenrator;

import android.util.Log;

import androidx.annotation.NonNull;

import java.io.IOException;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class APIs {

    MainActivity activity;
    String prompt;

    public APIs(MainActivity activity, String prompt) {
        this.activity = activity;
        this.prompt = prompt;
    }

    public static final MediaType JSON
            = MediaType.parse("application/json; charset=utf-8");

    public static String ApiKey =System.getenv("OPEN_API_KEY");

    public void postRequest() throws IOException {
        OkHttpClient client = new OkHttpClient();


        String requestBody = "{\n    \"prompt\": \" " +
                prompt +
                "\",\n    \"n\": 3,\n    \"size\": \"1024x1024\"\n  }";
        RequestBody requestBodyString= RequestBody.create(requestBody, JSON);

        Request request = new Request.Builder()
                .url("https://api.openai.com/v1/images/generations")
                .post(requestBodyString)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + ApiKey)
                .build();

//        try (Response response = client.newCall(request).execute()) {
//
//        }

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {

            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
                String data =response.body().string();
                Log.w("NIO",data);
                JsonUtils jsonUtils = new JsonUtils();
                try {
                    ArrayList<String> urls = jsonUtils.ParseJsonAndReturnUrlList(data);
                    activity.runOnUiThread(() -> {
                        activity.setAdapter(urls);
                    });
                }
                catch (Exception exception)
                {
                    Log.e("NIO",exception.toString());
                }

            }
        });
    }

}
