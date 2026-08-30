package zeev.fraiman.moonlanding.game;

import android.os.Handler;
import android.os.Looper;
import zeev.fraiman.moonlanding.model.LanderHistory;
import zeev.fraiman.moonlanding.model.LanderParams;
import zeev.fraiman.moonlanding.model.LanderState;
import zeev.fraiman.moonlanding.model.PhysicsEngine;

/**
 * Игровой цикл: управляет временем и обновлением состояния.
 */
public class GameLoop {
    public interface GameCallback {
        void onUpdate(LanderState state, boolean isThrusting);
    }

    public interface ThrustProvider {
        boolean isThrusting(LanderState state);
    }

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final GameCallback callback;
    
    private LanderParams params;
    private LanderState state;
    private ThrustProvider thrustProvider;
    private LanderHistory history;
    private boolean isRunning = false;
    private boolean lastThrust = false;

    private long lastTime;
    private double accumulator = 0;

    public GameLoop(GameCallback callback) {
        this.callback = callback;
    }

    public void start(LanderParams params, ThrustProvider thrustProvider, LanderHistory history) {
        this.params = params;
        this.thrustProvider = thrustProvider;
        this.history = history;
        this.state = LanderState.initial(params);
        this.isRunning = true;
        this.lastTime = System.currentTimeMillis();
        this.accumulator = 0;
        this.lastThrust = false;
        if (history != null) {
            history.clear();
            history.add(state.h, state.v, false);
        }
        handler.post(runnable);
    }

    public void stop() {
        isRunning = false;
        handler.removeCallbacks(runnable);
    }

    private final Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (!isRunning) return;

            long currentTime = System.currentTimeMillis();
            double frameTime = (currentTime - lastTime) / 1000.0;
            if (frameTime > 0.25) frameTime = 0.25;
            lastTime = currentTime;

            accumulator += frameTime;

            while (accumulator >= LanderParams.DT) {
                if (!state.isLanded) {
                    boolean thrustRequest = thrustProvider.isThrusting(state);
                    PhysicsEngine.StepResult result = PhysicsEngine.step(state, params, thrustRequest);
                    state = result.state;
                    lastThrust = result.actuallyThrusting; // Используем реальный флаг
                    if (history != null) {
                        history.add(state.h, state.v, lastThrust);
                    }
                }
                accumulator -= LanderParams.DT;
            }

            callback.onUpdate(state, lastThrust);

            if (!state.isLanded) {
                handler.postDelayed(this, 16);
            } else {
                isRunning = false;
            }
        }
    };
}
