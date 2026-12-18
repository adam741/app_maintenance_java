package cp.hasoub.com;

import android.graphics.Outline;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;

import androidx.core.content.res.ResourcesCompat;

/** Small UI helpers shared by the activities. */
final class Ui {

    private Ui() {}

    /** Clips a view to rounded corners (the PNG itself stays square). */
    static void roundCorners(View view, float radiusDp) {
        final float radiusPx = radiusDp * view.getResources().getDisplayMetrics().density;
        view.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View v, Outline outline) {
                outline.setRoundRect(0, 0, v.getWidth(), v.getHeight(), radiusPx);
            }
        });
        view.setClipToOutline(true);
    }

    /** Applies a font from res/font (works on every supported API level). */
    static void setFont(TextView textView, int fontRes) {
        Typeface typeface = ResourcesCompat.getFont(textView.getContext(), fontRes);
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
    }

    static float dp(View view, float value) {
        return value * view.getResources().getDisplayMetrics().density;
    }
}
