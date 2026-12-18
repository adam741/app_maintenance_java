package cp.hasoub.com;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;

import androidx.core.splashscreen.SplashScreen;

/**
 * Shows the logo (rounded corners, zoom-in with a slight bounce) and the app
 * name right under it for exactly 2 seconds, then opens the home screen.
 */
public class SplashActivity extends Activity {

    private static final long SPLASH_DURATION_MS = 2000L;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable openHome = new Runnable() {
        @Override
        public void run() {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View logo = findViewById(R.id.logo);
        TextView name = findViewById(R.id.app_name);

        Ui.roundCorners(logo, 40f);
        Ui.setFont(name, R.font.poppins_bold);

        // Logo: zoom in from 0.6 to 1.0 with a slight overshoot.
        logo.setScaleX(0.6f);
        logo.setScaleY(0.6f);
        logo.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(SPLASH_DURATION_MS)
                .setInterpolator(new OvershootInterpolator(1.70158f))
                .start();

        // App name: fades and slides in early, close behind the logo.
        name.setAlpha(0f);
        name.setTranslationY(Ui.dp(name, 6f));
        name.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(300L)
                .setDuration(1000L)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        handler.postDelayed(openHome, SPLASH_DURATION_MS);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(openHome);
        super.onDestroy();
    }
}
