package zeev.fraiman.moonlanding.model;

/**
 * Движок физики: вычисляет следующее состояние на основе текущего и входных данных.
 */
public class PhysicsEngine {

    public static class StepResult {
        public final LanderState state;
        public final boolean actuallyThrusting;

        public StepResult(LanderState state, boolean actuallyThrusting) {
            this.state = state;
            this.actuallyThrusting = actuallyThrusting;
        }
    }

    /**
     * Выполняет один шаг симуляции.
     */
    public static StepResult step(LanderState state, LanderParams params, boolean thrustOn) {
        if (state.isLanded) return new StepResult(state, false);

        double dt = LanderParams.DT;
        double fuelConsum = 0;
        double thrustForce = 0;
        boolean actuallyThrusting = false;

        // Расчет тяги и расхода топлива
        if (thrustOn && state.fuel > 0) {
            thrustForce = params.Fmax;
            fuelConsum = params.q * dt;
            actuallyThrusting = true;
        }

        // Текущая масса
        double m = params.mDry + state.fuel;

        // Ускорение: a = F_тяга/m - g (вверх положительно, но в ТЗ v положительна ВНИЗ)
        double a_down = LanderParams.G - (thrustForce / m);

        // Обновление скорости и высоты (Эйлер)
        double newV = state.v + a_down * dt;
        double newH = state.h - state.v * dt; 

        // Обновление топлива
        double newFuel = Math.max(0, state.fuel - fuelConsum);

        // Проверка касания
        boolean landed = newH <= 0;
        if (landed) {
            newH = 0;
        }

        return new StepResult(new LanderState(newH, newV, newFuel, state.t + dt, landed), actuallyThrusting);
    }
}
