package com.service.update;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.io.File;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnInject = findViewById(R.id.btnInject);
        TextView statusText = findViewById(R.id.statusText);

        btnInject.setOnClickListener(v -> {
            statusText.setText("⏳ Injecting...");
            btnInject.setEnabled(false);

            new Handler().postDelayed(() -> {
                try {
                    InputStream in = getAssets().open("cheat_script.lua");
                    File outFile = new File(getExternalFilesDir(null), "cheat_script.lua");
                    FileOutputStream out = new FileOutputStream(outFile);
                    byte[] buf = new byte[1024];
                    int len;
                    while ((len = in.read(buf)) > 0) out.write(buf, 0, len);
                    in.close(); out.close();

                    statusText.setText("✅ Cheat Siap!");
                    statusText.setTextColor(0xFF00FF00);
                    Toast.makeText(this, "Script siap. Jalankan di GameGuardian!", Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    statusText.setText("❌ Gagal");
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
                btnInject.setEnabled(true);

                new Handler().postDelayed(() -> {
                    Intent ff = getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                    if (ff != null) startActivity(ff);
                }, 500);
            }, 3000);
        });
    }
}