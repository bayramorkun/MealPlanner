package de.hwr.mealplanner;

import com.google.firebase.firestore.DocumentId;

// Ein Eintrag im Wochenplan: welches Rezept gibt es an welchem Tag?
public class PlanEntry {

    @DocumentId // kommt automatisch von Firestore
    private String id;
    private int day; // 0 ist Montag, 6 ist Sonntag
    private String recipeName;

    // Den leeren Konstruktor braucht Firestore beim Laden
    public PlanEntry() {
    }

    public PlanEntry(int day, String recipeName) {
        this.day = day;
        this.recipeName = recipeName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public String getRecipeName() {
        return recipeName;
    }

    public void setRecipeName(String recipeName) {
        this.recipeName = recipeName;
    }
}