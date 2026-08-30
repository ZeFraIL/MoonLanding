# Class: MainActivity

## 1. General Information
*   **Name:** `MainActivity`
*   **Type:** Activity
*   **Purpose:** The "brain" of the app. Handles logic, input, and state transitions.
*   **Interaction:** Responds to button clicks and touch events.

## 4. Lifecycle
*   **onCreate()**: Sets up UI, buttons, and preferences (language).
*   **onPause()**: Stops game loop to save battery.

## 5. Interface Interaction
*   **btnThrust**: Uses a "Touch Listener" to detect press/release.
*   **onUpdate()**: Refreshes altitude, speed, and fuel text on screen.

## 6. Interaction with other components
*   **`ScenarioGenerator`**: Gets mission parameters.
*   **`GameLoop`**: Feeds input and receives updates.
*   **`LanderView` / `GraphView`**: Visual outputs.

## 7. General logic
Listens for user input, feeds it to the math engine, and translates results into visible status updates.

## 8. Simplified explanation
**Explanation in simple words:**
The **Mission Control**. Like the room at NASA where people watch screens and make sure the astronaut lands safely.
