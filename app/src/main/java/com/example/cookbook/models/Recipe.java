package com.example.cookbook.models;

public class Recipe {
    private int id;
    private String title;
    private String ingredients;
    private String steps;
    private String time;
    private double rating;
    private String imageUrl;
    private boolean isTrending;
    
    public Recipe() {}
    
    public Recipe(int id, String title, String ingredients, String steps, String time) {
        this.id = id;
        this.title = title;
        this.ingredients = ingredients;
        this.steps = steps;
        this.time = time;
    }
    
    public Recipe(int id, String title, String ingredients, String steps, String time, double rating, String imageUrl, boolean isTrending) {
        this.id = id;
        this.title = title;
        this.ingredients = ingredients;
        this.steps = steps;
        this.time = time;
        this.rating = rating;
        this.imageUrl = imageUrl;
        this.isTrending = isTrending;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getIngredients() {
        return ingredients;
    }
    
    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }
    
    public String getSteps() {
        return steps;
    }
    
    public void setSteps(String steps) {
        this.steps = steps;
    }
    
    public String getTime() {
        return time;
    }
    
    public void setTime(String time) {
        this.time = time;
    }
    
    public double getRating() {
        return rating;
    }
    
    public void setRating(double rating) {
        this.rating = rating;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public boolean isTrending() {
        return isTrending;
    }
    
    public void setTrending(boolean trending) {
        isTrending = trending;
    }
}