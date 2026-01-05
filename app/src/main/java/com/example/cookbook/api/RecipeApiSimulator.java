package com.example.cookbook.api;

import com.example.cookbook.models.Recipe;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RecipeApiSimulator {
    
    private static final String[] TRENDING_IMAGES = {
        "https://i.imgur.com/5mPmJYO.jpeg",
        "https://i.imgur.com/KZpuufK.jpeg",
        "https://i.imgur.com/w6k5Hq5.jpeg",
        "https://i.imgur.com/xB4HKQ0.jpeg",
        "https://i.imgur.com/3tM7l1Q.jpeg"
    };
    
    private static final String[] RECIPE_TITLES = {
        "Spaghetti Carbonara",
        "Chicken Biryani",
        "Vegetable Stir Fry",
        "Chocolate Cake",
        "Greek Salad",
        "Beef Tacos",
        "Mushroom Risotto",
        "Pancakes",
        "Butter Chicken",
        "Caesar Salad"
    };
    
    private static final String[] INGREDIENTS = {
        "Pasta, Eggs, Bacon, Cheese, Black Pepper",
        "Rice, Chicken, Yogurt, Spices, Saffron",
        "Broccoli, Carrots, Bell Peppers, Soy Sauce, Garlic",
        "Flour, Sugar, Cocoa, Eggs, Butter, Milk",
        "Tomatoes, Cucumber, Feta Cheese, Olives, Olive Oil",
        "Beef, Tortillas, Lettuce, Tomatoes, Cheese",
        "Rice, Mushrooms, Onion, White Wine, Parmesan",
        "Flour, Eggs, Milk, Baking Powder, Butter",
        "Chicken, Tomatoes, Cream, Butter, Spices",
        "Romaine, Croutons, Parmesan, Caesar Dressing"
    };
    
    private static final String[] STEPS = {
        "1. Cook pasta\n2. Fry bacon\n3. Mix eggs and cheese\n4. Combine everything",
        "1. Marinate chicken\n2. Cook rice\n3. Layer and cook\n4. Garnish with fried onions",
        "1. Chop vegetables\n2. Heat oil\n3. Stir fry quickly\n4. Add sauce and serve",
        "1. Mix dry ingredients\n2. Add wet ingredients\n3. Bake at 350°F\n4. Cool and frost",
        "1. Chop vegetables\n2. Mix with cheese\n3. Add dressing\n4. Toss and serve",
        "1. Cook beef\n2. Warm tortillas\n3. Add toppings\n4. Serve with salsa",
        "1. Sauté mushrooms\n2. Add rice\n3. Add broth gradually\n4. Stir in cheese",
        "1. Mix batter\n2. Heat pan\n3. Pour batter\n4. Flip when bubbly",
        "1. Cook chicken\n2. Make sauce\n3. Combine and simmer\n4. Add cream",
        "1. Wash lettuce\n2. Add croutons\n3. Add dressing\n4. Toss with cheese"
    };
    
    private static final String[] TIMES = {
        "30 mins",
        "60 mins",
        "20 mins",
        "45 mins",
        "15 mins",
        "25 mins",
        "40 mins",
        "20 mins",
        "50 mins",
        "10 mins"
    };
    
    private static Random random = new Random();
    
    public static List<Recipe> getTrendingRecipes() {
        List<Recipe> trendingRecipes = new ArrayList<>();
        
        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(RECIPE_TITLES.length);
            double rating = 4.0 + (random.nextDouble() * 1.0);
            
            Recipe recipe = new Recipe(
                i + 100,
                RECIPE_TITLES[index],
                INGREDIENTS[index],
                STEPS[index],
                TIMES[index],
                Math.round(rating * 10.0) / 10.0,
                TRENDING_IMAGES[i % TRENDING_IMAGES.length],
                true
            );
            
            trendingRecipes.add(recipe);
        }
        
        return trendingRecipes;
    }
    
    public static Recipe getRandomRecipe() {
        int index = random.nextInt(RECIPE_TITLES.length);
        double rating = 3.5 + (random.nextDouble() * 1.5);
        
        return new Recipe(
            random.nextInt(1000),
            RECIPE_TITLES[index],
            INGREDIENTS[index],
            STEPS[index],
            TIMES[index],
            Math.round(rating * 10.0) / 10.0,
            TRENDING_IMAGES[random.nextInt(TRENDING_IMAGES.length)],
            random.nextBoolean()
        );
    }
    
    public static List<Recipe> searchRecipes(String query) {
        List<Recipe> results = new ArrayList<>();
        query = query.toLowerCase();
        
        for (int i = 0; i < RECIPE_TITLES.length; i++) {
            if (RECIPE_TITLES[i].toLowerCase().contains(query)) {
                double rating = 3.0 + (random.nextDouble() * 2.0);
                
                Recipe recipe = new Recipe(
                    i + 200,
                    RECIPE_TITLES[i],
                    INGREDIENTS[i],
                    STEPS[i],
                    TIMES[i],
                    Math.round(rating * 10.0) / 10.0,
                    TRENDING_IMAGES[i % TRENDING_IMAGES.length],
                    false
                );
                
                results.add(recipe);
            }
        }
        
        return results;
    }
}