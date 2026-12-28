
package com.may.bagbuddy;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.TextView;

public class AboutActivity extends Activity {

    private static final String APP_URL =
            "https://github.com/mayanurnesha/bagbuddy";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        Button btnBack = findViewById(R.id.btnBack);
        TextView tvWebsite = findViewById(R.id.tvWebsite);

        btnBack.setOnClickListener(v -> finish());

        tvWebsite.setOnClickListener(v -> {

            Intent browserIntent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(APP_URL)
            );

            startActivity(browserIntent);
        });
    }
}
