# Class: LanderHistory

## 1. General Information
*   **Name:** `LanderHistory`
*   **Type:** Data Storage / Model
*   **Purpose:** This class serves as a "flight recorder" or "Black Box." It saves every moment of the lander's journey.
*   **Interaction:** Filled by the `GameLoop` during flight and read by the graph later.

## 2. Variables
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `points` | `List<DataPoint>` | List of records. | Stores every altitude and speed recorded. |

## 3. Classroom Methods
### Method: `add`
*   **Type:** public
*   **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `altitude` | `double` | Current height |
| `velocity` | `double` | Current speed |
| `isThrusting` | `boolean` | Engine status |
*   **Logic:** Adds a new snapshot to the `points` list.
*   **When called:** Dozens of times per second during flight.

### Method: `clear`
*   **Logic:** Empties the list for a new game.

## 6. Interaction with other components
*   **`GameLoop`:** The primary "writer."
*   **UI/Graphing:** The primary "reader" used to draw the final chart.

## 7. General logic
The class is a simple wrapper around an `ArrayList` providing a chronological sequence of (Altitude, Velocity, Thrust).

## 8. Simplified explanation
**Explanation in simple words:**
Imagine a **Breadcrumb Trail**. As the lander flies, `LanderHistory` drops a breadcrumb every few feet. At the end, you can look back at the trail to see exactly where you went.
