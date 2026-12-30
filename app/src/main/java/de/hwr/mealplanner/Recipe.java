package de.hwr.mealplanner;

import com.google.firebase.firestore.DocumentId;

/**
 * Datenklasse für ein Rezept.
 * Firestore braucht den leeren Konstruktor sowie die Getter und Setter,
 * um ein Dokument automatisch in ein Objekt umzuwandeln (toObject).
 */
public class Recipe {

    @DocumentId // wird beim Lesen automatisch mit der Dokument-ID gefüllt
    private String id;
    private String name;
    private String category;
    private String ingredients;
    private String instructions;

    public Recipe() {
    }

    public Recipe(String name, String category, String ingredients, String instructions) {
        this.name = name;
        this.category = category;
        this.ingredients = ingredients;
        this.instructions = instructions;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
}