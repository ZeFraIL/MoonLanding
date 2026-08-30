# Class: SplashActivity

## 1. General Information
*   **Name:** `SplashActivity`
*   **Type:** Activity
*   **Purpose:** Entry point of the app. Displays a logo and provides a visual transition.
*   **Interaction:** Automatic (animation and timer).

## 4. Lifecycle
*   **onCreate()**: Called when app opens. Initializes layout, starts animation, and schedules transition to `MainActivity` after 4 seconds.

## 5. Interface Interaction
*   Displays `ivIcon` (ImageView) which animates moving downwards.

## 7. General logic
Wait -> Animate -> Switch. Creates a professional loading feel.

## 8. Simplified explanation
**Explanation in simple words:**
The **Movie Trailer**. It plays before the game starts to get you excited and show you the title.
