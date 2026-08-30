# Class: LanderParams

## 1. General Information
*   **Name:** `LanderParams`
*   **Type:** Model / Data Configuration Class
*   **Purpose:** Acts as a container for the physical constants and specifications of the lunar lander and the environment (like gravity). It defines "who" the lander is and "where" it begins its journey.
*   **Interaction:** It is passed into the `PhysicsEngine` and `RefusalStrategy` so they know the limits (like engine power) and the rules of the world (like gravity) they are calculating for.

## 2. Variables
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `G` | `double` | Moon's gravity constant (1.62 m/s²). | Used to calculate the downward pull on the lander. |
| `mDry` | `double` | The mass of the ship when empty of fuel. | Used to find the total mass of the lander for physics calculations. |
| `Fmax` | `double` | Maximum thrust force of the engine. | Determines how much the engine can counteract gravity. |
| `q` | `double` | Fuel consumption rate per second. | Used to subtract fuel when the engine is running. |
| `h0` | `double` | Initial starting height. | Sets the vertical starting point of the mission. |
| `v0` | `double` | Initial starting velocity. | Sets how fast the ship is moving (positive = down) at the start. |
| `fuel0` | `double` | Initial fuel amount. | Sets the starting gas available. |
| `DT` | `double` | Time step (0.05 seconds). | The "tick" of the simulation clock. |

## 3. Classroom Methods
### Method: `LanderParams(...)` (Constructor)
*   **Type:** public
*   **Return value:** A new `LanderParams` object.
*   **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `mDry` | `double` | Dry mass |
| `Fmax` | `double` | Max thrust |
| `q` | `double` | Consumption rate |
| `h0` | `double` | Start height |
| `v0` | `double` | Start velocity |
| `fuel0` | `double` | Start fuel |
*   **Logic:** Stores the input values into the class fields.
*   **When called:** When creating a new mission configuration.

### Method: `createDefault`
*   **Type:** public static
*   **Return value:** `LanderParams`
*   **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `h0` | `double` | Initial height |
| `v0` | `double` | Initial velocity |
| `fuel0` | `double` | Initial fuel |
*   **Logic:** Creates a "standard" lander with fixed mass (2000kg) and thrust (7000N) while letting the user choose the start location.
*   **When called:** Used by the application to quickly set up a simulation session.

## 6. Interaction with other components
*   Provides the "rules" and "specs" to the **PhysicsEngine**.
*   Tells the **Autopilot (RefusalStrategy)** what forces are available to stop the fall.

## 7. General logic
This class is a passive data holder. It ensures that every part of the program uses the same numbers for gravity and engine strength.

## 8. Simplified explanation
**Explanation in simple words:**
Think of this as the **"Technical Specs"** sticker on a car. It tells you the engine horsepower, the weight of the car, and how big the gas tank is. It doesn't drive the car, but the driver needs to know these numbers to drive safely.
