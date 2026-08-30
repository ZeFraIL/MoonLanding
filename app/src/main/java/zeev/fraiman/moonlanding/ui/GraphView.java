package zeev.fraiman.moonlanding.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.List;

import zeev.fraiman.moonlanding.model.LanderHistory;

/**
 * Custom View to display Velocity vs Altitude graph.
 */
public class GraphView extends View {
    private List<LanderHistory.DataPoint> points;
    private final Paint paintWhite = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint paintRed = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint paintAxis = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint paintText = new Paint(Paint.ANTI_ALIAS_FLAG);

    public GraphView(Context context) {
        super(context);
        init();
    }

    public GraphView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paintWhite.setColor(Color.WHITE);
        paintWhite.setStrokeWidth(4f);
        paintWhite.setStyle(Paint.Style.STROKE);

        paintRed.setColor(Color.RED);
        paintRed.setStrokeWidth(4f);
        paintRed.setStyle(Paint.Style.STROKE);

        paintAxis.setColor(Color.GRAY);
        paintAxis.setStrokeWidth(2f);

        paintText.setColor(Color.WHITE);
        paintText.setTextSize(32f);
    }

    public void setData(List<LanderHistory.DataPoint> points) {
        this.points = points;
        invalidate();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int w = MeasureSpec.getSize(widthMeasureSpec);
        int h = MeasureSpec.getSize(heightMeasureSpec);
        
        // If we are in a dialog, we might want a default size if not specified
        if (MeasureSpec.getMode(widthMeasureSpec) == MeasureSpec.AT_MOST) {
            w = 800;
        }
        if (MeasureSpec.getMode(heightMeasureSpec) == MeasureSpec.AT_MOST) {
            h = 600;
        }
        
        setMeasuredDimension(w, h);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (points == null || points.isEmpty()) return;

        int w = getWidth();
        int h = getHeight();
        float margin = 80f;

        // Find min/max values for scaling
        double maxH = 0;
        double maxV = 0;
        double minV = 0;
        for (LanderHistory.DataPoint p : points) {
            if (p.altitude > maxH) maxH = p.altitude;
            if (p.velocity > maxV) maxV = p.velocity;
            if (p.velocity < minV) minV = p.velocity;
        }

        if (maxH == 0) maxH = 1;
        
        // Vertical scale: ensure 0 is always visible
        double vRange = Math.max(maxV, 0.1) - Math.min(minV, -0.1);
        if (vRange == 0) vRange = 1;
        
        // Helper to convert velocity to Y coordinate
        // zeroY is the vertical position of velocity = 0
        float zeroY = (float) (h - margin - ((-Math.min(minV, 0)) / vRange) * (h - 2 * margin));
        if (minV >= 0) zeroY = h - margin; // If only positive velocities, 0 is at the bottom

        // Draw axes
        canvas.drawLine(margin, zeroY, w - margin, zeroY, paintAxis); // X axis (Velocity = 0 line)
        canvas.drawLine(margin, margin, margin, h - margin, paintAxis); // Y axis

        // Labels
        canvas.drawText("Alt (m)", w - margin - 100, zeroY + 40, paintText);
        canvas.save();
        canvas.rotate(-90, 40, h / 2f);
        canvas.drawText("Vel (m/s)", 40, h / 2f, paintText);
        canvas.restore();

        float lastX = -1, lastY = -1;
        for (LanderHistory.DataPoint p : points) {
            // X axis: Alt max (left) -> 0 (right)
            float x = (float) (margin + (1.0 - p.altitude / maxH) * (w - 2 * margin));
            
            // Y axis: 0 velocity is at zeroY. Positive v is ABOVE zeroY.
            float y = (float) (zeroY - (p.velocity / vRange) * (h - 2 * margin));

            if (lastX != -1) {
                canvas.drawLine(lastX, lastY, x, y, p.isThrusting ? paintRed : paintWhite);
            }
            lastX = x;
            lastY = y;
        }

        // Legends
        paintText.setColor(Color.WHITE);
        canvas.drawCircle(margin + 50, margin, 10, paintWhite);
        canvas.drawText(": Engine OFF", margin + 70, margin + 10, paintText);
        
        paintText.setColor(Color.RED);
        canvas.drawCircle(margin + 50, margin + 40, 10, paintRed);
        canvas.drawText(": Engine ON", margin + 70, margin + 50, paintText);

        // Start marker
        if (!points.isEmpty()) {
            LanderHistory.DataPoint start = points.get(0);
            float startX = (float) (margin + (1.0 - start.altitude / maxH) * (w - 2 * margin));
            float startY = (float) (zeroY - (start.velocity / vRange) * (h - 2 * margin));
            paintText.setColor(Color.CYAN);
            canvas.drawCircle(startX, startY, 8, paintText);
            canvas.drawText("START", startX + 10, startY - 10, paintText);
        }
    }
}
