package com.example.cookbook.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;
import com.example.cookbook.models.Recipe;
import java.util.ArrayList;
import java.util.List;

public class RecipeDBHelper extends SQLiteOpenHelper {
    
    private static final String DATABASE_NAME = "cookbook.db";
    private static final int DATABASE_VERSION = 1;
    
    public static final String TABLE_RECIPES = "recipe";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_INGREDIENTS = "ingredients";
    public static final String COLUMN_STEPS = "steps";
    public static final String COLUMN_TIME = "time";
    public static final String COLUMN_FAVORITE = "favorite";
    
    private static final String CREATE_TABLE_RECIPES = 
        "CREATE TABLE " + TABLE_RECIPES + " (" +
        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
        COLUMN_TITLE + " TEXT NOT NULL, " +
        COLUMN_INGREDIENTS + " TEXT NOT NULL, " +
        COLUMN_STEPS + " TEXT NOT NULL, " +
        COLUMN_TIME + " TEXT, " +
        COLUMN_FAVORITE + " INTEGER DEFAULT 0" +
        ");";
    
    public RecipeDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_RECIPES);
    }
    
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPES);
        onCreate(db);
    }
    
    public long addRecipe(Recipe recipe) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COLUMN_TITLE, recipe.getTitle());
        values.put(COLUMN_INGREDIENTS, recipe.getIngredients());
        values.put(COLUMN_STEPS, recipe.getSteps());
        values.put(COLUMN_TIME, recipe.getTime());
        values.put(COLUMN_FAVORITE, 0);
        
        long id = db.insert(TABLE_RECIPES, null, values);
        db.close();
        
        return id;
    }
    
    public List<Recipe> getAllRecipes() {
        List<Recipe> recipes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        Cursor cursor = db.query(
            TABLE_RECIPES,
            new String[]{COLUMN_ID, COLUMN_TITLE, COLUMN_INGREDIENTS, COLUMN_STEPS, COLUMN_TIME, COLUMN_FAVORITE},
            null, null, null, null,
            COLUMN_ID + " DESC"
        );
        
        if (cursor.moveToFirst()) {
            do {
                Recipe recipe = new Recipe();
                recipe.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                recipe.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
                recipe.setIngredients(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INGREDIENTS)));
                recipe.setSteps(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STEPS)));
                recipe.setTime(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIME)));
                
                recipes.add(recipe);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        
        return recipes;
    }
    
    public List<Recipe> getFavoriteRecipes() {
        List<Recipe> recipes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        Cursor cursor = db.query(
            TABLE_RECIPES,
            new String[]{COLUMN_ID, COLUMN_TITLE, COLUMN_INGREDIENTS, COLUMN_STEPS, COLUMN_TIME, COLUMN_FAVORITE},
            COLUMN_FAVORITE + " = ?",
            new String[]{"1"},
            null, null,
            COLUMN_ID + " DESC"
        );
        
        if (cursor.moveToFirst()) {
            do {
                Recipe recipe = new Recipe();
                recipe.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                recipe.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
                recipe.setIngredients(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INGREDIENTS)));
                recipe.setSteps(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STEPS)));
                recipe.setTime(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIME)));
                
                recipes.add(recipe);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        
        return recipes;
    }
    
    public int updateRecipe(Recipe recipe) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COLUMN_TITLE, recipe.getTitle());
        values.put(COLUMN_INGREDIENTS, recipe.getIngredients());
        values.put(COLUMN_STEPS, recipe.getSteps());
        values.put(COLUMN_TIME, recipe.getTime());
        
        int rowsAffected = db.update(
            TABLE_RECIPES,
            values,
            COLUMN_ID + " = ?",
            new String[]{String.valueOf(recipe.getId())}
        );
        
        db.close();
        
        return rowsAffected;
    }
    
    public int deleteRecipe(int recipeId) {
        SQLiteDatabase db = this.getWritableDatabase();
        
        int rowsAffected = db.delete(
            TABLE_RECIPES,
            COLUMN_ID + " = ?",
            new String[]{String.valueOf(recipeId)}
        );
        
        db.close();
        
        return rowsAffected;
    }
    
    public int toggleFavorite(int recipeId, boolean isFavorite) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COLUMN_FAVORITE, isFavorite ? 1 : 0);
        
        int rowsAffected = db.update(
            TABLE_RECIPES,
            values,
            COLUMN_ID + " = ?",
            new String[]{String.valueOf(recipeId)}
        );
        
        db.close();
        
        return rowsAffected;
    }
    
    public Recipe getRecipeById(int recipeId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Recipe recipe = null;
        
        Cursor cursor = db.query(
            TABLE_RECIPES,
            new String[]{COLUMN_ID, COLUMN_TITLE, COLUMN_INGREDIENTS, COLUMN_STEPS, COLUMN_TIME, COLUMN_FAVORITE},
            COLUMN_ID + " = ?",
            new String[]{String.valueOf(recipeId)},
            null, null, null
        );
        
        if (cursor != null && cursor.moveToFirst()) {
            recipe = new Recipe();
            recipe.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            recipe.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
            recipe.setIngredients(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INGREDIENTS)));
            recipe.setSteps(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STEPS)));
            recipe.setTime(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIME)));
        }
        
        if (cursor != null) {
            cursor.close();
        }
        
        db.close();
        
        return recipe;
    }
}