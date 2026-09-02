# YatraSetu Organizer Refactor

Architecture updated from the supplied reference prompt.

- `Login.java` owns the single common JavaFX `Stage`.
- Every `*View` is a normal Java class.
- Every view owns one `Scene` field and exposes one `get...Scene(Runnable)` method.
- View constructors were removed for navigation/data transfer.
- Navigation is object-based through `OrganizerNavigation`.
- Back navigation uses `Runnable` callbacks and restores the previous `Scene`.
- `OrganizerSidebar` is the reusable Organizer sidebar used by all Organizer view scenes.
- `OrganizerDashboard` is now a reusable UI-helper class rather than a JavaFX layout.
- No view extends `VBox`, `HBox`, `BorderPane`, `Application`, or another JavaFX node.
- No view uses `getScene()`.
- No page navigation creates a new `Stage`.
- No static shared `Scene` or static shared UI controls were introduced.
- Existing UI/helper methods and feature-specific view classes were retained.
- Brand profile data and custom-trip chat data now use setters before scene creation.

Validation performed:
- Java source brace balance checked.
- View inheritance checked.
- Static Scene fields checked.
- `new Stage()` page navigation checked.
- `getScene()` usage in views checked.
- `build()` / `buildUI()` methods and calls checked.
- Each view checked for exactly one Scene field, callback field, and Scene getter.
- View constructors checked and removed.
