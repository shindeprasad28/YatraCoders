# YatraSetu - Final Clean JavaFX Structure

- Java 17 / JavaFX 21
- MVC + DAO
- Common Stage via `Login.homeStage`
- Normal View classes with exactly one `private Scene scene`
- Scene getters are the entry point
- Runnable callbacks are used for back navigation
- Shared `view/common/Sidebar` and `TopBar`
- Legacy/removed dashboard features were removed from the source tree
- Traveler Marketplace is retained as a final Traveler feature
- Analytics exists only in Admin
- Traveler has no Subscription
