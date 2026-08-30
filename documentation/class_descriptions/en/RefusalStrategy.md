# Class: RefusalStrategy

## 1. General Information
*   **Name:** `RefusalStrategy`
*   **Type:** Logic / Controller (Autopilot)
*   **Purpose:** Implements an automatic landing algorithm (Autopilot). It decides when to fire the engines to ensure a safe landing.
*   **Interaction:** Monitors the `LanderState` and returns a `boolean` (True = Engine On, False = Engine Off) to the simulation loop.

## 2. Variables
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `H_SAFE` | `double` | Transition height (5.0m). | Switches logic from "fast brake" to "soft descent." |
| `K_BRAKE` | `double` | Braking coefficient (0.93). | Safety factor to start braking before it's too late. |
| `V_TD` | `double` | Target touchdown speed. | The speed we want at the ground (0.5 m/s). |
| `isBraking` | `boolean` | State memory. | Keeps the engine state consistent (Hysteresis). |

## 3. Classroom Methods
### Method: `shouldThrust`
*   **Type:** public
*   **Return value:** `boolean`
*   **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `s` | `LanderState` | Current state |
| `params` | `LanderParams` | Physical limits |
*   **Logic:**
    *   **High Altitude:** Calculates the "Braking Distance." It checks: "If I turn the engine on now, can I stop before hitting the ground?"
    *   **Low Altitude (< 5m):** Tries to maintain a slow, controlled fall speed proportional to the height.
*   **When called:** Every physics tick when in Autopilot mode.

### Method: `reset`
*   **Type:** public
*   **Return value:** void
*   **Logic:** Clears the `isBraking` memory for a fresh flight.

## 6. Interaction with other components
*   Acts as an "Artificial Pilot" that replaces user input when Autopilot is enabled.
*   Communicates its decision to the **PhysicsEngine** through the main loop.

## 7. General logic
The strategy uses a "Braking Curve" algorithm. It constantly predicts the required distance to stop and compares it to the current height. Near the ground, it switches to a "Soft Landing" mode.

## 8. Simplified explanation
**Explanation in simple words:**
This is the **"Computer Pilot."** It is like the automatic braking system in a modern car. It looks at the speedometer and the distance to the stop sign and pushes the brake pedal for you so you stop perfectly at the line.
