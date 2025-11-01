// app/src/main/java/.../NameActivity.java
package your.package.name;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_name);

        TextView textWelcome = findViewById(R.id.textWelcome);
        Button buttonThankYou = findViewById(R.id.buttonThankYou);
        Button buttonDontCall = findViewById(R.id.buttonDontCall);

        String name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        if (name != null && !name.isEmpty()) {
            // "Welcome Jason!" using the localized format string
            String msg = getString(R.string.welcome_name, name);
            textWelcome.setText(msg);
        } else {
            textWelcome.setText(R.string.welcome_plain);
        }

        buttonDontCall.setOnClickListener(v -> {
            setResult(0);
            finish();
        });

        buttonThankYou.setOnClickListener(v -> {
            setResult(1);
            finish();
        });
    }
}
