package com.example.lab4;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText noteEditText;
    private TextView statusTextView;
    private TextView titleTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        noteEditText = findViewById(R.id.noteEditText);
        statusTextView = findViewById(R.id.statusTextView);
        titleTextView = findViewById(R.id.titleTextView);

        registerForContextMenu(noteEditText);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.action_text_black) {
            titleTextView.setTextColor(Color.BLACK);
            noteEditText.setTextColor(Color.BLACK);
            statusTextView.setText(R.string.status_black_text);
            return true;
        } else if (itemId == R.id.action_text_blue) {
            int blue = Color.rgb(21, 101, 192);
            titleTextView.setTextColor(blue);
            noteEditText.setTextColor(blue);
            statusTextView.setText(R.string.status_blue_text);
            return true;
        } else if (itemId == R.id.action_show_status) {
            boolean showStatus = !item.isChecked();
            item.setChecked(showStatus);
            statusTextView.setVisibility(showStatus ? View.VISIBLE : View.GONE);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View view, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, view, menuInfo);

        if (view.getId() == R.id.noteEditText) {
            getMenuInflater().inflate(R.menu.context_menu, menu);
            menu.setHeaderTitle(R.string.context_menu_title);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.context_clear) {
            noteEditText.setText("");
            statusTextView.setText(R.string.status_cleared);
            return true;
        } else if (itemId == R.id.context_fill) {
            noteEditText.setText(R.string.sample_note);
            noteEditText.setSelection(noteEditText.length());
            statusTextView.setText(R.string.status_filled);
            return true;
        } else if (itemId == R.id.context_toggle_enabled) {
            boolean enabled = !noteEditText.isEnabled();
            noteEditText.setEnabled(enabled);
            statusTextView.setText(enabled ? R.string.status_enabled : R.string.status_disabled);
            Toast.makeText(this, enabled ? R.string.toast_enabled : R.string.toast_disabled, Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}
