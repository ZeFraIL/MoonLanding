package zeev.fraiman.moonlanding.generator;

import java.util.Random;
import zeev.fraiman.moonlanding.model.LanderParams;
import zeev.fraiman.moonlanding.model.LanderState;
import zeev.fraiman.moonlanding.model.PhysicsEngine;
import zeev.fraiman.moonlanding.model.RefusalStrategy;

/**
 * Генератор гарантированно решаемых сценариев.
 */
public class ScenarioGenerator {
    private final Random random = new Random();
    private final RefusalStrategy checkerStrategy = new RefusalStrategy();

    // Диапазоны генерации (калиброванные в ТЗ)
    private static final double H_MIN = 400;
    private static final double H_MAX = 1000;
    private static final double V_MIN = 20;
    private static final double V_MAX = 40;
    private static final double FUEL_MIN = 150;
    private static final double FUEL_MAX = 250;

    /**
     * Генерирует новый решаемый сценарий.
     */
    public LanderParams generate() {
        int attempts = 0;
        while (attempts < 100) {
            double h0 = H_MIN + random.nextDouble() * (H_MAX - H_MIN);
            double v0 = V_MIN + random.nextDouble() * (V_MAX - V_MIN);
            double fuel0 = FUEL_MIN + random.nextDouble() * (FUEL_MAX - FUEL_MIN);

            LanderParams candidate = LanderParams.createDefault(h0, v0, fuel0);
            if (isSolvable(candidate)) {
                return candidate;
            }
            attempts++;
        }
        // Если за 100 попыток не нашли, возвращаем какой-то заведомо легкий вариант
        return LanderParams.createDefault(500, 20, 300);
    }

    private boolean isSolvable(LanderParams params) {
        LanderState state = LanderState.initial(params);
        checkerStrategy.reset();
        
        int maxSteps = 10000;
        int steps = 0;
        while (!state.isLanded && steps < maxSteps) {
            boolean thrust = checkerStrategy.shouldThrust(state, params);
            state = PhysicsEngine.step(state, params, thrust).state;
            steps++;
        }
        
        // Решаемым считаем сценарий, где посадка мягче 5 м/с (по ТЗ)
        return state.isLanded && state.v <= 5.0 && state.fuel >= 0;
    }
}
