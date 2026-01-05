package com.example.cookbook.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.cookbook.R;
import com.example.cookbook.models.Recipe;
import java.util.List;
import androidx.core.content.ContextCompat;
public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {
    
    private List<Recipe> recipeList;
    private OnRecipeClickListener onRecipeClickListener;
    
    public interface OnRecipeClickListener {
        void onRecipeClick(Recipe recipe);
    }
    
    public RecipeAdapter(List<Recipe> recipeList, OnRecipeClickListener onRecipeClickListener) {
        this.recipeList = recipeList;
        this.onRecipeClickListener = onRecipeClickListener;
    }
    
    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recipe, parent, false);
        return new RecipeViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);
        
        holder.recipeTitle.setText(recipe.getTitle());
        
        String ingredientsPreview = recipe.getIngredients();
        if (ingredientsPreview.length() > 50) {
            ingredientsPreview = ingredientsPreview.substring(0, 50) + "...";
        }
        holder.ingredientsPreview.setText(ingredientsPreview);
        
        holder.recipeTime.setText(recipe.getTime());
        
        if (recipe.getRating() > 0) {
            holder.recipeRating.setText("⭐ " + recipe.getRating());
            holder.recipeRating.setVisibility(View.VISIBLE);
        } else {
            holder.recipeRating.setVisibility(View.GONE);
        }
        
        if (recipe.isTrending()) {
            holder.trendingBadge.setVisibility(View.VISIBLE);
        } else {
            holder.trendingBadge.setVisibility(View.GONE);
        }
        
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onRecipeClickListener != null) {
                    onRecipeClickListener.onRecipeClick(recipe);
                }
            }
        });
        
        holder.favoriteIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.favoriteIcon.setImageResource(R.drawable.ic_favorite_filled_small);
            }
        });
    }
    
    @Override
    public int getItemCount() {
        return recipeList.size();
    }
    
    public void updateRecipes(List<Recipe> newRecipes) {
        recipeList.clear();
        recipeList.addAll(newRecipes);
        notifyDataSetChanged();
    }
    
    static class RecipeViewHolder extends RecyclerView.ViewHolder {
        TextView recipeTitle;
        TextView ingredientsPreview;
        TextView recipeTime;
        TextView recipeRating;
        TextView trendingBadge;
        ImageView favoriteIcon;
        
        RecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            
            recipeTitle = itemView.findViewById(R.id.recipe_title);
            ingredientsPreview = itemView.findViewById(R.id.recipe_ingredients_preview);
            recipeTime = itemView.findViewById(R.id.recipe_time);
            recipeRating = itemView.findViewById(R.id.recipe_rating);
            trendingBadge = itemView.findViewById(R.id.trending_badge);
            favoriteIcon = itemView.findViewById(R.id.favorite_icon);
        }
    }
}