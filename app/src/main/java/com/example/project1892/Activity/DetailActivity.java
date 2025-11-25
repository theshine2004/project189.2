package com.example.project1892.Activity;

import android.os.Bundle;
import android.view.View;

import com.bumptech.glide.Glide;
import com.example.project1892.Domain.ItemDomain;
import com.example.project1892.R;
import com.example.project1892.databinding.ActivityDetailBinding;

public class DetailActivity extends BaseActivity {
    ActivityDetailBinding binding;
    private ItemDomain object;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        getIntentExtra();
        setVariable();
    }

    private void setVariable() {
        if (object != null) {
            binding.titleTxt.setText(object.getTitle());
            binding.addressTxt.setText(object.getAddress());
            binding.ratingTxt.setText(String.valueOf(object.getRating()));
            binding.ratingBar.setRating((float) object.getRating());
            binding.descriptionTxt.setText(object.getDescription());
            binding.priceTxt.setText("$" + object.getPrice());

            Glide.with(this)
                    .load(object.getPic())
                    .into(binding.pic);

            binding.backBtn.setOnClickListener(v -> finish());
        }
    }

    private void getIntentExtra() {
        object = (ItemDomain) getIntent().getSerializableExtra("object");
    }
}
