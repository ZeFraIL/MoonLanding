package zeev.fraiman.moonlanding.model;

/**
 * Иммутабельный снимок состояния лунного модуля.
 */
public class LanderState {
    public final double h;      // Высота (м)
    public final double v;      // Скорость (м/с, вниз > 0)
    public final double fuel;   // Остаток топлива (кг)
    public final double t;      // Время от начала миссии (с)
    public final boolean isLanded; // Флаг касания поверхности

    public LanderState(double h, double v, double fuel, double t, boolean isLanded) {
        this.h = h;
        this.v = v;
        this.fuel = fuel;
        this.t = t;
        this.isLanded = isLanded;
    }

    /**
     * Создает начальное состояние на основе параметров.
     */
    public static LanderState initial(LanderParams params) {
        return new LanderState(params.h0, params.v0, params.fuel0, 0, false);
    }
}
