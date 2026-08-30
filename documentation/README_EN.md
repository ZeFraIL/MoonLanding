# 📱 Android Application Documentation (LEVEL 10/10)
________________________________________
## 🧾 General Information
**Project Name:**
MoonLanding

**Author(s):**
Zeev Fraiman

**Date:**
August 30, 2026

**Language:**
Java

**Development Environment:**
Android Studio

**Android Version (minSdk / targetSdk):**
minSdk 28 / targetSdk 37
________________________________________
## 🎯 Project Goal
•	The application solves the task of simulating a lunar module landing, requiring precision and resource management.
•	This task is important as it combines physics simulation, real-time control, and educational elements (analyzing flight strategies).
•	Target audience: Fans of retro space simulators, students interested in physics simulations, and casual gamers.
________________________________________
## 📌 Application Requirements
### Functional Requirements
•	Generate guaranteed solvable landing scenarios.
•	Provide real-time control of engine thrust via user input.
•	Display flight parameters: altitude, velocity, and fuel.
•	Assess landing quality based on touchdown velocity.
•	Display a reference landing (autopilot) for any scenario.
•	Visualize velocity as a function of altitude via a graph.
•	Support English and Russian languages.

### Non-functional Requirements
•	**Performance:** Deterministic physics engine with a fixed time step (0.05s).
•	**Usability:** Simple, intuitive controls and clear feedback (visual and text).
•	**Reliability:** Decoupled physics model ensuring consistent behavior across devices.
________________________________________
## 🧠 General Architecture
•	**Chosen approach:**
–	MVC (Model-View-Controller)

•	**Why it was chosen:**
This approach separates the mathematical simulation (Model) from the user interface (View), with the Activity (Controller) managing the interaction. This makes the physics engine easily testable without Android dependencies.

•	**Main system components:**
- `PhysicsEngine`: Pure Java logic for state integration.
- `MainActivity`: Orchestrates UI, input, and game lifecycle.
- `GameLoop`: Manages timing and synchronization.
- `LanderView` & `GraphView`: Custom UI components for visualization.
________________________________________
## 🧩 UML Diagram
[MainActivity] –> [GameLoop]
[GameLoop] –> [PhysicsEngine]
[MainActivity] –> [LanderView / GraphView]
[ScenarioGenerator] –> [RefusalStrategy] –> [PhysicsEngine]
________________________________________
## 📁 Package Structure
- `zeev.fraiman.moonlanding.model`: Data classes and Physics logic (pure Java).
- `zeev.fraiman.moonlanding.generator`: Logic for scenario creation.
- `zeev.fraiman.moonlanding.game`: Lifecycle and loop management.
- `zeev.fraiman.moonlanding.ui`: Custom Views and UI-specific components.

**Why these packages?**
- Separation of concerns: Physics is isolated from UI.
- Scalability: Easy to add new views or generators without touching core physics.
________________________________________
## 🧩 Detailed Class Description
### 📌 Class: MainActivity
**Role:** Controller
**Responsibility:** Initializing components, handling user input, updating UI strings, and managing transitions between game states.
**Main methods:**
- `onCreate()` — Initializes UI and preferences.
- `onUpdate()` — Receives state updates from GameLoop and refreshes views.
- `showResult()` — Handles landing logic and score display.
- `showGraphDialog()` — Displays flight history.

### 📌 Class: PhysicsEngine
**Role:** Model (Core)
**Responsibility:** Calculating the next state of the lander based on current state and thrust.
**Main methods:**
- `step()` — Performs Euler integration.

### 📌 Class: GameLoop
**Role:** Timing Manager
**Responsibility:** Ensuring fixed-step physics execution regardless of frame rate.
________________________________________
## 🔄 Application Workflow
1. Splash Screen animation (4s).
2. Language selection (first launch).
3. Landing conditions help dialog.
4. User clicks START -> ScenarioGenerator creates a mission.
5. GameLoop starts -> Physics updates -> UI refreshes.
6. User lands or crashes -> Result screen -> Analyze graph or watch Demo.
________________________________________
## 🎨 UI/UX Analysis
•	**Why the interface is made this way:** It combines a retro "1985" look (green text on black) with modern graphical feedback for better intuition.
•	**Principles used:**
–	Simplicity: Only one main control button.
–	Logic: Information grouped by relevance.
–	Accessibility: Large text and high-contrast colors.
•	**Potential improvements:** Adding sound effects and haptic feedback for better immersion.
________________________________________
## ⚙️ Multithreading
•	**Used tools:**
- `Handler` / `Runnable` (Main Loop)
•	**Why chosen:** Simplifies UI updates as the game loop runs on the main thread (acceptable for lightweight physics), ensuring thread safety for UI elements.
•	**Prevention:**
–	ANR: Physics calculations are lightweight.
–	Memory leaks: Callbacks are removed in `onPause`.
________________________________________
## 💾 Data Management
•	**Storage:** `SharedPreferences`.
•	**Why chosen:** Ideal for small amounts of data like high scores and user preferences (language).
•	**Ensuring correctness:** Immediate `.apply()` or `.commit()` after changes.
________________________________________
## 🧪 Testing
•	**Unit Tests:**
– `CorePhysicsTest`: Verifies free fall, thrust calculations, and RefusalStrategy success.
– `ScenarioGeneratorSolvability`: Verifies that 100% of generated scenarios are winnable.
________________________________________
## 🐞 Error Handling
•	**Handled cases:** Out of fuel during flight, excessive landing speed, and invalid scenario generation (retries).
•	**Reaction:** Visual feedback (result status) and options to retry or watch reference landing.
________________________________________
## ⚡ Performance
•	**Optimizations:** Fixed-step integration prevents "tunneling" and ensures stability. Custom Views use optimized `onDraw` calls.
________________________________________
## 🚀 Expansion Possibilities
•	Add wind or lateral movement (2D landing).
•	Implement a level system with increasing gravity or decreasing fuel efficiency.
•	Add online leaderboards.
