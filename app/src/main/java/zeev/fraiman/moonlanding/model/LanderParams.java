package zeev.fraiman.moonlanding.model;

/**
 * Физические параметры и константы миссии.
 */
public class LanderParams {
    // Константы Луны
    public static final double G = 1.62; // м/с²

    // Характеристики модуля (калиброванные значения из ТЗ)
    public final double mDry;      // Сухая масса (кг)
    public final double Fmax;      // Максимальная тяга (Н)
    public final double q;         // Удельный расход топлива (кг/с)

    // Начальные условия конкретного сценария
    public final double h0;        // Начальная высота (м)
    public final double v0;        // Начальная скорость (м/с, вниз > 0)
    public final double fuel0;     // Начальное топливо (кг)

    // Шаг интеграции
    public static final double DT = 0.05;

    public LanderParams(double mDry, double Fmax, double q, double h0, double v0, double fuel0) {
        this.mDry = mDry;
        this.Fmax = Fmax;
        this.q = q;
        this.h0 = h0;
        this.v0 = v0;
        this.fuel0 = fuel0;
    }

    /**
     * Создает параметры по умолчанию для калибровки или тестов.
     */
    public static LanderParams createDefault(double h0, double v0, double fuel0) {
        return new LanderParams(2000, 7000, 10, h0, v0, fuel0);
    }
}
