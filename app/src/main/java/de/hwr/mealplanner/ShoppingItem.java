package de.hwr.mealplanner;

import com.google.firebase.firestore.DocumentId;

// Ein Artikel auf der Einkaufsliste, z. B. "Milch" mit der Menge "1 Liter"
public class ShoppingItem {

    @DocumentId // kommt automatisch von Firestore
    private String id;
    private String name;
    private String amount; // kann auch leer bleiben
    private boolean done; // true, wenn der Artikel abgehakt ist

    // Den leeren Konstruktor braucht Firestore beim Laden
    public ShoppingItem() {
    }

    public ShoppingItem(String name, String amount) {
        this.name = name;
        this.amount = amount;
        this.done = false; // neue Artikel sind noch nicht abgehakt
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

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}