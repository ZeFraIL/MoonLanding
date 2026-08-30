package zeev.fraiman.moonlanding;

import org.junit.Test;
import static org.junit.Assert.*;

import zeev.fraiman.moonlanding.model.LanderParams;
import zeev.fraiman.moonlanding.model.LanderState;
import zeev.fraiman.moonlanding.model.PhysicsEngine;
import zeev.fraiman.moonlanding.model.RefusalStrategy;

public class CorePhysicsTest {

    @Test
    public void testFreeFall() {
        // Старт с высоты 1000м, скорость 0, без тяги
        LanderParams params = LanderParams.createDefault(1000, 0, 100);
        LanderState state = LanderState.initial(params);

        // Один шаг
        state = PhysicsEngine.step(state, params, false).state;
        
        // v = v0 + g*dt = 0 + 1.62*0.05 = 0.081
        assertEquals(0.081, state.v, 0.0001);
        // h = h0 - v0*dt = 1000 - 0 = 1000
        assertEquals(1000.0, state.h, 0.0001);
        
        // Второй шаг
        state = PhysicsEngine.step(state, params, false).state;
        // v = 0.081 + 1.62*0.05 = 0.162
        assertEquals(0.162, state.v, 0.0001);
        // h = 1000 - 0.081*0.05 = 999.99595
        assertEquals(999.99595, state.h, 0.0001);
    }

    @Test
    public void testFullThrustBraking() {
        // Начальная скорость 10, включаем тягу
        LanderParams params = LanderParams.createDefault(100, 10, 100);
        LanderState state = LanderState.initial(params);
        
        // a_down = g - F/m = 1.62 - 7000/2100 = 1.62 - 3.333 = -1.7133 (замедление)
        state = PhysicsEngine.step(state, params, true).state;
        
        assertTrue(state.v < 10.0); // скорость должна уменьшиться
        assertTrue(state.fuel < 100.0); // топливо должно уменьшиться
    }

    @Test
    public void testRefusalStrategySuccess() {
        // Сценарий: h=500, v=30, fuel=300 (топлива должно хватить)
        LanderParams params = LanderParams.createDefault(500, 30, 300);
        LanderState state = LanderState.initial(params);
        RefusalStrategy strategy = new RefusalStrategy();

        int maxSteps = 10000;
        int steps = 0;
        while (!state.isLanded && steps < maxSteps) {
            boolean thrust = strategy.shouldThrust(state, params);
            state = PhysicsEngine.step(state, params, thrust).state;
            steps++;
        }

        assertTrue("Модуль должен прилуниться", state.isLanded);
        assertTrue("Посадка должна быть мягкой (v < 2.0). Скорость: " + state.v, state.v <= 2.0);
        assertTrue("Топливо не должно закончиться", state.fuel >= 0);
    }

    @Test
    public void testScenarioGeneratorSolvability() {
        zeev.fraiman.moonlanding.generator.ScenarioGenerator generator = new zeev.fraiman.moonlanding.generator.ScenarioGenerator();
        RefusalStrategy strategy = new RefusalStrategy();

        for (int i = 0; i < 100; i++) {
            LanderParams params = generator.generate();
            LanderState state = LanderState.initial(params);
            strategy.reset();

            int steps = 0;
            while (!state.isLanded && steps < 10000) {
                boolean thrust = strategy.shouldThrust(state, params);
                state = PhysicsEngine.step(state, params, thrust).state;
                steps++;
            }

            assertTrue("Сценарий " + i + " должен быть решаемым. v=" + state.v, state.isLanded && state.v <= 5.0 && state.fuel >= 0);
        }
    }
}
