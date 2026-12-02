package edu.example.practicalfive;

import android.content.Intent;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.view.KeyEvent;
import android.app.Activity;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        EditText input = findViewById(R.id.municipalityInput);
        input.setOnEditorActionListener((view, actionId, event) -> {
            boolean enter = event != null && event.getAction() == KeyEvent.ACTION_DOWN
                    && event.getKeyCode() == KeyEvent.KEYCODE_ENTER;
            if (enter || (event == null && (actionId == EditorInfo.IME_ACTION_GO || actionId == EditorInfo.IME_ACTION_DONE))) {
                String raw = view.getText().toString();
                String name = TextProcessor.processMunicipality(raw);
                if (raw.trim().isEmpty()) {
                    input.setError(getString(R.string.empty_error));
                    return true;
                }
                if (name == null) {
                    input.setError(getString(R.string.invalid_error));
                    return true;
                }
                Intent intent = new Intent(MainActivity.this, Municipality.class);
                intent.putExtra(TextProcessor.EXTRA_MUNICIPALITY, name);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }
}
