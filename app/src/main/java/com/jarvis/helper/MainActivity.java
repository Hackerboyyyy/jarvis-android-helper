package com.jarvis.helper;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        handleCommand(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleCommand(intent);
    }

    private void handleCommand(Intent intent) {
        Uri data = intent.getData();

        if (data == null || !"open".equals(data.getHost())) {
            finish();
            return;
        }

        String app = data.getQueryParameter("app");
        String packageName = null;

        if ("youtube".equalsIgnoreCase(app)) {
            packageName = "com.google.android.youtube";
        } else if ("chrome".equalsIgnoreCase(app)) {
            packageName = "com.android.chrome";
        }

        if (packageName == null) {
            Toast.makeText(this, "App not supported", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        try {
            Intent launchIntent =
                getPackageManager().getLaunchIntentForPackage(packageName);

            if (launchIntent == null) {
                Toast.makeText(this, "App not installed", Toast.LENGTH_SHORT).show();
            } else {
                launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(launchIntent);
            }

        } catch (Exception error) {
            Toast.makeText(this, "Could not open app", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
