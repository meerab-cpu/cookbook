package com.example.cookbook.activities;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cookbook.R;
import com.example.cookbook.database.RecipeDBHelper;

public class AddRecipeActivity extends AppCompatActivity {
    
    private EditText titleInput;
    private EditText timeInput;
    private EditText ingredientsInput;
    private EditText stepsInput;
    private Button cancelButton;
    private Button saveButton;
    private RecipeDBHelper dbHelper;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_recipe);
        
        dbHelper = new RecipeDBHelper(this);
        
        titleInput = findViewById(R.id.recipe_title_input);
        timeInput = findViewById(R.id.recipe_time_input);
        ingredientsInput = findViewById(R.id.ingredients_input);
        stepsInput = findViewById(R.id.steps_input);
        cancelButton = findViewById(R.id.cancel_button);
        saveButton = findViewById(R.id.save_button);
        
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveRecipe();
            }
        });
    }
    
    private void saveRecipe() {
        String title = titleInput.getText().toString().trim();
        String time = timeInput.getText().toString().trim();
        String ingredients = ingredientsInput.getText().toString().trim();
        String steps = stepsInput.getText().toString().trim();
        
        if (title.isEmpty() || time.isEmpty() || ingredients.isEmpty() || steps.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("time", time);
        values.put("ingredients", ingredients);
        values.put("steps", steps);
        
        long newRowId = db.insert("recipe", null, values);
        
        if (newRowId != -1) {
            Toast.makeText(this, "Recipe saved successfully!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(AddRecipeActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Failed to save recipe", Toast.LENGTH_SHORT).show();
        }
        
        db.close();
    }
    
    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}