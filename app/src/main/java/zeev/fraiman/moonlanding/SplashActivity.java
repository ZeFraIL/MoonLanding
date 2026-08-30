package zeev.fraiman.moonlanding;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        final ImageView ivIcon = findViewById(R.id.ivIcon);

        // Wait for the view to be laid out to get its height if needed, 
        // but we can just use screen height for the target.
        ivIcon.post(new Runnable() {
            @Override
            public void run() {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                float screenHeight = displayMetrics.heightPixels;
                
                // Animate from current position (top) to near the bottom
                ivIcon.animate()
                        .translationY(screenHeight - ivIcon.getHeight() - 100)
                        .setDuration(4000)
                        .start();
            }
        });

        // After 4 seconds, start MainActivity and finish SplashActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        }, 4000);
    }
}