package zeev.fraiman.moonlanding.model;

/**
 * Реализация эталонной стратегии посадки.
 */
public class RefusalStrategy {
    private static final double H_SAFE = 5.0;      // м
    private static final double K_BRAKE = 0.93;    // Коэффициент запаса включения основной тяги
    private static final double V_TD = 0.5;        // Целевая скорость касания, м/с
    private static final double C_V = 2.0;         // Градиент скорости в фазе доводки
    private static final double EPS = 0.15;        // Гистерезис, м/с
    private static final double FUEL_RESERVE = 30.0; // кг

    private boolean isBraking = false; // Состояние "основное торможение началось"

    public void reset() {
        isBraking = false;
    }

    /**
     * Определяет, должен ли работать двигатель на данном шаге.
     */
    public boolean shouldThrust(LanderState s, LanderParams params) {
        double m = params.mDry + s.fuel;
        // Эффективное замедление при полной тяге: a_net = (F/m) - g
        double aNet = (params.Fmax / m) - LanderParams.G;
        
        // Тормозной потенциал: какую скорость можем погасить за оставшуюся высоту
        double hEffective = Math.max(0, s.h - H_SAFE);
        double vMaxCanBrake = Math.sqrt(2 * aNet * hEffective);

        if (s.h > H_SAFE) {
            // Фаза 1 и 2: свободное падение до критической точки, затем торможение
            // Используем гистерезис, чтобы избежать слишком частого переключения
            if (s.v >= K_BRAKE * vMaxCanBrake) {
                isBraking = true;
            } else if (s.v < (K_BRAKE - 0.05) * vMaxCanBrake) {
                isBraking = false;
            }
            return isBraking;
        } else {
            // Фаза 3: доводка у поверхности
            if (s.fuel <= FUEL_RESERVE && s.fuel > 0) return true; // Аварийный режим

            double vTarget = V_TD + C_V * (s.h / H_SAFE);
            if (s.v > vTarget + EPS) {
                isBraking = true;
            } else if (s.v < vTarget - EPS) {
                isBraking = false;
            }
            return isBraking;
        }
    }
}
