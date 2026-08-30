# Class: LanderState

## 1. General Information
*   **Name:** `LanderState`
*   **Type:** Model / Snapshot Class
*   **Purpose:** Represents the status of the lander at one specific moment in time.
*   **Interaction:** It is the output of the `PhysicsEngine`. Every time the simulation "ticks," a new `LanderState` is created to show where the ship has moved.

## 2. Variables
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `h` | `double` | Current height above the surface. | Used to check if the lander has touched or crashed into the ground. |
| `v` | `double` | Current velocity. | Shows how fast the ship is falling or rising. |
| `fuel` | `double` | Remaining fuel. | Indicates how much "life" the engines have left. |
| `t` | `double` | Elapsed mission time. | Tracks how many seconds have passed since the start. |
| `isLanded` | `boolean` | Status flag. | Set to `true` when the ship hits the ground (height <= 0). |

## 3. Classroom Methods
### Method: `LanderState(...)` (Constructor)
*   **Type:** public
*   **Return value:** A new `LanderState`.
*   **Logic:** Saves the current physical status of the ship.
*   **When called:** Every time a physics step is calculated.

### Method: `initial`
*   **Type:** public static
*   **Return value:** `LanderState`
*   **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `params` | `LanderParams` | Initial parameters |
*   **Logic:** Creates the "Frame 0" of the simulation using the starting values from the parameters.
*   **When called:** At the very beginning of a new mission.

## 6. Interaction with other components
*   Passed to the **UI** to update graphs and the ship's position on screen.
*   Passed to the **PhysicsEngine** as the "old state" to calculate what the "next state" should be.

## 7. General logic
`LanderState` is immutable (it cannot be changed after creation). To move the ship, the program creates a sequence of new `LanderState` objects—like frames in a movie.

## 8. Simplified explanation
**Explanation in simple words:**
This is a **"Snapshot"** of the lander's dashboard. It shows the altimeter, speedometer, and fuel gauge at one exact millisecond.
