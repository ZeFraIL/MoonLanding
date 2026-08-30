package zeev.fraiman.moonlanding.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import zeev.fraiman.moonlanding.model.LanderParams;
import zeev.fraiman.moonlanding.model.LanderState;

/**
 * Custom View для отрисовки графики симулятора.
 */
public class LanderView extends View {

    private final Paint moonPaint = new Paint();
    private final Paint landerPaint = new Paint();
    private final Paint firePaint = new Paint();
    private final Path landerPath = new Path();

    private LanderState state;
    private LanderParams params;
    private boolean isThrusting;

    public LanderView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        moonPaint.setColor(Color.GRAY);
        moonPaint.setStyle(Paint.Style.FILL);

        landerPaint.setColor(Color.WHITE);
        landerPaint.setStyle(Paint.Style.STROKE);
        landerPaint.setStrokeWidth(3f);

        firePaint.setColor(Color.YELLOW);
        firePaint.setStyle(Paint.Style.FILL);
    }

    public void update(LanderState state, LanderParams params, boolean isThrusting) {
        this.state = state;
        this.params = params;
        this.isThrusting = isThrusting;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (state == null || params == null) return;

        int w = getWidth();
        int h = getHeight();

        // Отрисовка поверхности Луны
        canvas.drawRect(0, h - 50, w, h, moonPaint);

        // Масштабирование высоты
        // Высота старта h0 -> верх экрана (чуть ниже индикаторов)
        // Высота 0 -> поверхность Луны (h - 50)
        float moonY = h - 50;
        float startY = 100; // отступ сверху
        float currentY = moonY - (float)(state.h / params.h0 * (moonY - startY));

        // Отрисовка модуля
        drawLander(canvas, w / 2f, currentY);

        // Отрисовка огня
        if (isThrusting && state.fuel > 0 && !state.isLanded) {
            drawFire(canvas, w / 2f, currentY);
        }
    }

    private void drawLander(Canvas canvas, float x, float y) {
        landerPath.reset();
        landerPath.moveTo(x - 20, y);
        landerPath.lineTo(x + 20, y);
        landerPath.lineTo(x + 15, y - 30);
        landerPath.lineTo(x - 15, y - 30);
        landerPath.close();
        canvas.drawPath(landerPath, landerPaint);
        
        // Ножки
        canvas.drawLine(x - 20, y, x - 30, y + 10, landerPaint);
        canvas.drawLine(x + 20, y, x + 30, y + 10, landerPaint);
    }

    private void drawFire(Canvas canvas, float x, float y) {
        Path firePath = new Path();
        firePath.moveTo(x - 10, y);
        firePath.lineTo(x + 10, y);
        firePath.lineTo(x, y + 40);
        firePath.close();
        canvas.drawPath(firePath, firePaint);
    }
}
