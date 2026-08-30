# Class: PhysicsEngine

## 1. General Information
*   **Name:** `PhysicsEngine`
*   **Type:** Logic / Utility Class
*   **Purpose:** The "engine" that calculates movement. It uses physics formulas to determine how the lander moves based on gravity and engine thrust.
*   **Interaction:** Takes the current `LanderState` and user input (Thrust On/Off), then returns a new `StepResult` containing the updated state.

## 3. Classroom Methods
### Method: `step`
*   **Type:** public static
*   **Return value:** `StepResult` (Contains the new `LanderState` and a flag if thrust actually happened).
*   **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `state` | `LanderState` | Current state |
| `params` | `LanderParams` | Physical rules |
| `thrustOn` | `boolean` | Is button pressed? |
*   **What does the method do:**
    1.  If already landed, do nothing.
    2.  Check if there's fuel: If `thrustOn` is true and fuel > 0, calculate thrust force.
    3.  Find total mass (Dry Mass + Fuel).
    4.  Calculate acceleration ($a = Gravity - Thrust/Mass$).
    5.  Update velocity and height using the small time step ($DT$).
    6.  Update fuel and check if the ship has hit the ground.
*   **When called:** Repeatedly by the main simulation loop.
*   **What is important to understand:** This method handles the actual "laws of physics" for the game.

## 6. Interaction with other components
*   Called repeatedly by the main simulation loop (usually inside a Timer or Thread).
*   Uses `LanderParams` as the rulebook and `LanderState` as the current reality.

## 7. General logic
It performs basic Newtonian integration. It calculates the net force, then the acceleration, and uses that to change the speed and position over a tiny slice of time (0.05s).

## 8. Simplified explanation
**Explanation in simple words:**
This is the **"World Simulator."** If you tell it, "I'm at 100 meters, falling at 10 m/s, and I just hit the gas," the PhysicsEngine does the math and says, "Okay, 0.05 seconds later, you are now at 99.5 meters and falling slightly slower."
