# Class: GameLoop

## 1. General Information
*   **Name:** `GameLoop`
*   **Type:** Logic Controller / Animation Timer
*   **Purpose:** This class acts as the "heartbeat" of the game. It manages the passage of time and ensures the physics of the lander are updated at a steady rate.
*   **Interaction:** It connects the physics engine, the user's input (thrusting), and the visual display.

## 2. Variables
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `handler` | `Handler` | Android scheduling utility. | Runs the loop every ~16ms. |
| `callback` | `GameCallback` | Link to the UI. | Sends updated data to the screen. |
| `state` | `LanderState` | Current status. | Tracks the ship's position. |
| `isRunning` | `boolean` | Status flag. | Controls the loop lifecycle. |
| `accumulator` | `double` | Time bucket. | Ensures stable physics updates. |

## 3. Classroom Methods
### Method: `start`
*   **Type:** public
*   **Return value:** void
*   **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `params` | `LanderParams` | Mission specs |
| `thrustProvider` | `ThrustProvider` | Input source |
| `history` | `LanderHistory` | Flight recorder |
*   **Logic:** Resets the lander, clears history, and triggers the first "tick" of the loop.
*   **When called:** When the user or demo starts.

### Method: `stop`
*   **Type:** public
*   **Logic:** Ends the game and stops the handler callbacks.

## 6. Interaction with other components
*   **`PhysicsEngine`:** Called repeatedly to move the lander.
*   **`ThrustProvider`:** Interface used to query the engine button status.
*   **`LanderHistory`:** Records altitude and speed during flight.

## 7. General logic
The class uses a "Fixed Timestep" approach. Instead of updating physics based on how fast the phone is, it updates in tiny, perfect slices of time (0.05s).

## 8. Simplified explanation
**Explanation in simple words:**
Imagine a **Film Projector**. The `GameLoop` is the motor turning the reels. It ensures that 60 pictures pass in front of the lamp every second, so the movie looks smooth.
