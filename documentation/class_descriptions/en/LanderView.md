# Class: LanderView

## 1. General Information
*   **Name:** `LanderView`
*   **Type:** Custom View
*   **Purpose:** Draws a visual representation of the rocket and moon surface.
*   **Interaction:** Passive (updates from activity).

## 3. Classroom Methods
### Method: `onDraw`
*   **Type:** protected
*   **Logic:** Calculates rocket Y-position based on altitude. Draws moon, lander, and fire.
*   **When called:** Automatically by Android when `invalidate()` is called.

## 8. Simplified explanation
**Explanation in simple words:**
The **Puppet Show**. It takes data "strings" from the engine and moves the "puppet" (rocket) so the audience can see what's happening.
