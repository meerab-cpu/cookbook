package com.example.cookbook.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;
import android.widget.LinearLayout;
import com.example.cookbook.R;
import com.example.cookbook.adapters.RecipeAdapter;
import com.example.cookbook.api.RecipeApiSimulator;
import com.example.cookbook.database.RecipeDBHelper;
import com.example.cookbook.models.Recipe;
import java.util.ArrayList;
import java.util.List;
import android.widget.Toast;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recipesRecyclerView;
    private RecipeAdapter recipeAdapter;
    private Button addRecipeBtn;
    private LinearLayout navHome, navSearch, navFavorites, navProfile;
    private View profileButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recipesRecyclerView = findViewById(R.id.recipes_recyclerview);
        addRecipeBtn = findViewById(R.id.add_recipe_btn);
        profileButton = findViewById(R.id.profile_button);
        navHome = findViewById(R.id.nav_home);
        navSearch = findViewById(R.id.nav_search);
        navFavorites = findViewById(R.id.nav_favorites);
        navProfile = findViewById(R.id.nav_profile);

        setupRecyclerView();
        setupClickListeners();
        setupNavigationListeners();
        setNavActive(navHome);
    }

    private void setupRecyclerView() {
        List<Recipe> trendingRecipes = RecipeApiSimulator.getTrendingRecipes();

        RecipeDBHelper dbHelper = new RecipeDBHelper(this);
        List<Recipe> userRecipes = dbHelper.getAllRecipes();
        dbHelper.close();

        List<Recipe> allRecipes = new ArrayList<>();
        allRecipes.addAll(trendingRecipes);
        allRecipes.addAll(userRecipes);

        for (Recipe recipe : userRecipes) {
            recipe.setTrending(false);
        }

        recipeAdapter = new RecipeAdapter(allRecipes, new RecipeAdapter.OnRecipeClickListener() {
            @Override
            public void onRecipeClick(Recipe recipe) {
                Intent intent = new Intent(MainActivity.this, RecipeDetailActivity.class);
                intent.putExtra("recipe_id", recipe.getId());
                intent.putExtra("recipe_title", recipe.getTitle());
                intent.putExtra("recipe_ingredients", recipe.getIngredients());
                intent.putExtra("recipe_steps", recipe.getSteps());
                intent.putExtra("recipe_time", recipe.getTime());
                startActivity(intent);
            }
        });

        recipesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        recipesRecyclerView.setAdapter(recipeAdapter);
    }

    private void setupClickListeners() {
        addRecipeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddRecipeActivity.class);
                startActivity(intent);
            }
        });

        profileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });
    }

    private void setupNavigationListeners() {
        navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setNavActive(navHome);
            }
        });

        navSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setNavActive(navSearch);
                Toast.makeText(MainActivity.this, "Search feature coming soon", Toast.LENGTH_SHORT).show();
            }
        });

        navFavorites.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setNavActive(navFavorites);
                Toast.makeText(MainActivity.this, "Favorites feature coming soon", Toast.LENGTH_SHORT).show();
            }
        });

        navProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setNavActive(navProfile);
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });
    }

    private void setNavActive(LinearLayout activeNav) {
        resetNavColors();

        TextView homeText = (TextView) navHome.getChildAt(1);
        TextView searchText = (TextView) navSearch.getChildAt(1);
        TextView favText = (TextView) navFavorites.getChildAt(1);
        TextView profileText = (TextView) navProfile.getChildAt(1);

        homeText.setTextColor(getResources().getColor(android.R.color.darker_gray));
        searchText.setTextColor(getResources().getColor(android.R.color.darker_gray));
        favText.setTextColor(getResources().getColor(android.R.color.darker_gray));
        profileText.setTextColor(getResources().getColor(android.R.color.darker_gray));

        if (activeNav == navHome) {
            homeText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else if (activeNav == navSearch) {
            searchText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else if (activeNav == navFavorites) {
            favText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else if (activeNav == navProfile) {
            profileText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }
    }

    private void resetNavColors() {
        TextView homeText = (TextView) navHome.getChildAt(1);
        TextView searchText = (TextView) navSearch.getChildAt(1);
        TextView favText = (TextView) navFavorites.getChildAt(1);
        TextView profileText = (TextView) navProfile.getChildAt(1);

        homeText.setTextColor(getResources().getColor(android.R.color.darker_gray));
        searchText.setTextColor(getResources().getColor(android.R.color.darker_gray));
        favText.setTextColor(getResources().getColor(android.R.color.darker_gray));
        profileText.setTextColor(getResources().getColor(android.R.color.darker_gray));
    }

    @Override
    protected void onResume() {
        super.onResume();
        setupRecyclerView();
    }
}