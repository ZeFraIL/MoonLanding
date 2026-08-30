# План реализации игры «Посадка на Луну»

Создание Android-приложения на Java, которое моделирует посадку лунного модуля с гарантированно решаемыми сценариями, двумя режимами отображения («1985» и «Симулятор») и демонстрацией эталонной стратегии.

## User Review Required

> [!IMPORTANT]
> **Калибровка параметров:** Начальные значения тяги и расхода топлива могут потребовать корректировки после первых тестов для достижения идеального игрового баланса.
> **Режим «1985»:** Будет реализован как текстовый интерфейс, максимально приближенный к духу старых игр.

## Proposed Changes

### Core (Математическое ядро)

Чистая Java-реализация физики и логики, не зависящая от Android framework для легкости тестирования.

#### [NEW] [LanderParams.java](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/java/zeev/fraiman/moonlanding/model/LanderParams.java)
Константы физической модели (g, сухая масса, тяга, расход) и настройки калибровки.

#### [NEW] [LanderState.java](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/java/zeev/fraiman/moonlanding/model/LanderState.java)
Иммутабельный класс, представляющий состояние модуля (высота, скорость, топливо, время) в конкретный момент.

#### [NEW] [PhysicsEngine.java](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/java/zeev/fraiman/moonlanding/model/PhysicsEngine.java)
Реализация шага интегрирования методом Эйлера (Δt = 0.05 с).

#### [NEW] [RefusalStrategy.java](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/java/zeev/fraiman/moonlanding/model/RefusalStrategy.java)
Реализация эталонной стратегии (тормозной потенциал + доводка у поверхности).

---

### Generator (Генератор миссий)

#### [NEW] [ScenarioGenerator.java](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/java/zeev/fraiman/moonlanding/generator/ScenarioGenerator.java)
Случайная генерация условий с обязательной проверкой решаемости через `RefusalStrategy`.

---

### UI & Game Logic (Интерфейс и игровой цикл)

#### [MODIFY] [MainActivity.java](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/java/zeev/fraiman/moonlanding/MainActivity.java)
Основной контроллер игры, управление переключением экранов (Старт, Полет, Результат).

#### [NEW] [LanderView.java](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/java/zeev/fraiman/moonlanding/ui/LanderView.java)
Custom View для отрисовки модуля, поверхности Луны и индикаторов в режиме «Симулятор».

#### [NEW] [GameLoop.java](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/java/zeev/fraiman/moonlanding/game/GameLoop.java)
Управление временем игры, фиксированные шаги физики, синхронизация с частотой обновления экрана.

#### [MODIFY] [activity_main.xml](file:///C:/Users/zeevf/AndroidStudioProjects/MoonLanding/app/src/main/res/layout/activity_main.xml)
Разметка основного экрана с кнопкой двигателя и текстовыми полями для режима «1985».

---

## Verification Plan

### Automated Tests
- **JUnit тесты для PhysicsEngine:** проверка свободного падения и торможения.
- **Тест генератора:** запуск 1000 итераций генерации для подтверждения 100% решаемости эталонной стратегией.
- **Тест детерминированности:** проверка того, что одни и те же входы дают идентичные результаты симуляции.

### Manual Verification
- Проверка работы кнопки «Двигатель» (обработка `ACTION_DOWN` и `ACTION_UP`).
- Сравнение отображения в режимах «1985» и «Симулятор».
- Визуальная проверка анимации эталонной посадки после аварии.
