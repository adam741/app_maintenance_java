package cp.hasoub.com;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

/** Home screen: header with logo and app name, plus a maintenance notice. */
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Draw behind the status bar (transparent, dark icons).
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        WindowInsetsControllerCompat controller =
                new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        controller.setAppearanceLightStatusBars(true);

        setContentView(R.layout.activity_main);

        final View root = findViewById(R.id.root);
        final View header = findViewById(R.id.header);
        final View body = findViewById(R.id.body);
        final int headerPaddingTop = header.getPaddingTop();

        Ui.roundCorners(findViewById(R.id.header_logo), 10f);
        Ui.setFont((TextView) findViewById(R.id.header_title), R.font.poppins_bold);
        Ui.setFont((TextView) findViewById(R.id.title), R.font.poppins_bold);
        Ui.setFont((TextView) findViewById(R.id.subtitle), R.font.poppins_medium);

        // Keep the header below the status bar and the body above the nav bar.
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            header.setPadding(
                    header.getPaddingLeft(),
                    headerPaddingTop + bars.top,
                    header.getPaddingRight(),
                    header.getPaddingBottom());
            body.setPadding(body.getPaddingLeft(), 0, body.getPaddingRight(), bars.bottom);
            return windowInsets;
        });
        ViewCompat.requestApplyInsets(root);
    }
}
