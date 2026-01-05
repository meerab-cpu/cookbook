package com.example.cookbook.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cookbook.R;

public class RecipeDetailActivity extends AppCompatActivity {
    
    private TextView recipeTitle;
    private TextView recipeTimeBadge;
    private TextView ingredientsContent;
    private TextView stepsContent;
    private ImageView backButton;
    private ImageView favoriteButton;
    private Button editButton;
    private Button shareButton;
    
    private boolean isFavorite = false;
    private String recipeId;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);
        
        recipeTitle = findViewById(R.id.recipe_title);
        recipeTimeBadge = findViewById(R.id.recipe_time_badge);
        ingredientsContent = findViewById(R.id.ingredients_content);
        stepsContent = findViewById(R.id.steps_content);
        backButton = findViewById(R.id.back_button);
        favoriteButton = findViewById(R.id.favorite_button);
        editButton = findViewById(R.id.edit_button);
        shareButton = findViewById(R.id.share_button);
        
        loadRecipeData();
        setupClickListeners();
    }
    
    private void loadRecipeData() {
        Intent intent = getIntent();
        String title = intent.getStringExtra("recipe_title");
        String time = intent.getStringExtra("recipe_time");
        String ingredients = intent.getStringExtra("recipe_ingredients");
        String steps = intent.getStringExtra("recipe_steps");
        
        if (title != null) {
            recipeTitle.setText(title);
        }
        
        if (time != null) {
            recipeTimeBadge.setText("⏱ " + time);
        }
        
        if (ingredients != null) {
            ingredientsContent.setText(formatText(ingredients));
        }
        
        if (steps != null) {
            stepsContent.setText(formatText(steps));
        }
    }
    
    private String formatText(String text) {
        return text.replace("\\n", "\n").replace("- ", "• ").replace("1.", "\n1.").replace("2.", "\n2.").replace("3.", "\n3.").replace("4.", "\n4.").replace("5.", "\n5.");
    }
    
    private void setupClickListeners() {
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        
        favoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleFavorite();
            }
        });
        
        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(RecipeDetailActivity.this, "Edit feature coming soon", Toast.LENGTH_SHORT).show();
            }
        });
        
        shareButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareRecipe();
            }
        });
    }
    
    private void toggleFavorite() {
        isFavorite = !isFavorite;
        
        if (isFavorite) {
            favoriteButton.setImageResource(R.drawable.ic_favorite_filled);
            Toast.makeText(this, "Added to favorites", Toast.LENGTH_SHORT).show();
        } else {
            favoriteButton.setImageResource(R.drawable.ic_favorite_border);
            Toast.makeText(this, "Removed from favorites", Toast.LENGTH_SHORT).show();
        }
    }
    
    private void shareRecipe() {
        String title = recipeTitle.getText().toString();
        String ingredients = ingredientsContent.getText().toString();
        String steps = stepsContent.getText().toString();
        
        String shareText = "Check out this recipe from CookBook+!\n\n" +
                         "🍽 " + title + "\n\n" +
                         "📋 Ingredients:\n" + ingredients + "\n\n" +
                         "👨‍🍳 Steps:\n" + steps + "\n\n" +
                         "Shared via CookBook+ by Inshrah Sajal";
        
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Recipe: " + title);
        
        startActivity(Intent.createChooser(shareIntent, "Share Recipe"));
    }
}