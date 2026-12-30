package de.hwr.mealplanner;

import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;

/**
 * Gemeinsame Oberklasse aller Screens. Hier steht alles, was sonst in jeder
 * Activity doppelt wäre: Navigationsleiste, Logout, Firebase-Zugriff, Meldungen.
 */

public abstract class BaseActivity extends AppCompatActivity {

    protected final FirebaseAuth auth = FirebaseAuth.getInstance();
    protected final FirebaseFirestore db = FirebaseFirestore.getInstance();

    /** Lädt das Layout und hält Abstand zu Statusleiste, Systemleiste und Tastatur. */
    protected void showScreen(int layoutId) {
        EdgeToEdge.enable(this);
        setContentView(layoutId);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets space = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
            view.setPadding(space.left, space.top, space.right, space.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }

    /** Jeder Nutzer hat eigene Daten unter users/{uid}/... */
    protected CollectionReference userCollection(String name) {
        String userId = auth.getCurrentUser().getUid();
        return db.collection("users")
                .document(userId)
                .collection(name);
    }

    protected void showMessage(String text) {
        Toast.makeText(getApplicationContext(), text, Toast.LENGTH_LONG).show();
    }

    /** Wird bei allen Firestore-Zugriffen als Fehlerbehandlung benutzt. */
    protected void showError(Exception e) {
        // Direkt nach dem Logout meldet Firestore fehlende Rechte, das ist kein echter Fehler
        if (auth.getCurrentUser() != null) {
            showMessage(getString(R.string.error_database, e.getMessage()));
        }
    }

}
