package com.project.imagegenrator;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.bumptech.glide.Glide;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView=findViewById(R.id.recycle_view);
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false)
        );
        EditText editText= findViewById(R.id.edt_prompt);
        Button btn_generate = findViewById(R.id.btn_generate);
        btn_generate.setOnClickListener(v -> {
            APIs api= new APIs(MainActivity.this,editText.getText().toString());
            try {
                api.postRequest();
            } catch (IOException e) {
                Toast.makeText(MainActivity.this,"NIO exception",Toast.LENGTH_SHORT).show();
            }

        });

    }


    public void setAdapter(ArrayList<String> urls)
    {
        ImageAdapter imageAdapter= new ImageAdapter(this, urls);
        recyclerView.setAdapter(imageAdapter);

    }


    public static class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ViewHolder>
    {
        Activity activity;
        List<String> datatset;


        public ImageAdapter(Activity activity, List<String> datatset) {
            this.activity = activity;
            this.datatset = datatset;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(activity).inflate(R.layout.listitem,parent,false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Glide.with(activity).load(datatset.get(position)).into(holder.imageView);

        }

        @Override
        public int getItemCount() {
            return datatset.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder
        {
            ImageView imageView;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                imageView = itemView.findViewById(R.id.imageView);
            }
        }

    }


}