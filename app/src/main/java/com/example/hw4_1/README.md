Click the **gear icon (⚙)** in the TopBar to open the Settings screen.

From there you can change the **auto-increment interval**  
(1s / 2s / 3s / 5s).

---

##  Tech Used

- Jetpack Compose (Material 3)
- ViewModel + StateFlow
- `collectAsStateWithLifecycle`
- Kotlin coroutines (`delay` + `viewModelScope.launch`)

---

## AI use

AI help me to solve this: The `TopAppBar` in Material 3 is an **experimental API** in this Compose version,
which requires the annotation:

```kotlin
@OptIn(ExperimentalMaterial3Api::class)