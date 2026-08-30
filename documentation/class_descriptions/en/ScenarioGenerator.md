# Class: ScenarioGenerator

## 1. General Information
*   **Name:** `ScenarioGenerator`
*   **Type:** Level Generator / Math Utility
*   **Purpose:** This class creates the starting conditions for a game. It ensures that the game is solvable.
*   **Interaction:** Used by `MainActivity` before a game starts.

## 3. Classroom Methods
### Method: `generate`
*   **Type:** public
*   **Return value:** `LanderParams`
*   **Logic:** Tries random start values (height, speed, fuel). If the level is beatable according to `isSolvable()`, it returns it.
*   **When called:** When the user clicks "Start".

### Method: `isSolvable`
*   **Type:** private
*   **Return value:** `boolean`
*   **Logic:** Runs a "fast-forward" simulation using the autopilot. If the AI lands safely, it returns `true`.

## 6. Interaction with other components
*   **`LanderParams`:** The "output" product.
*   **`PhysicsEngine`:** Used inside `isSolvable` for super-speed simulation.
*   **`RefusalStrategy`:** The "tester" AI pilot.

## 7. General logic
This class uses a "Monte Carlo" approach: it tries random ideas and checks if they work using a simulation.

## 8. Simplified explanation
**Explanation in simple words:**
Imagine a **Level Designer** who is also a pro-gamer. He throws random obstacles on a map, then tries to play it himself. If he can beat it, he gives the map to you.
