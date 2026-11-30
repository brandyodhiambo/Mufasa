# Mufasa Design System

[![](https://jitpack.io/v/brandyodhiambo/Mufasa.svg)](https://jitpack.io/#brandyodhiambo/Mufasa)


A themeable Jetpack Compose design system for Android. Mufasa gives you a consistent
theme (colours, typography, shapes, spacing) and a set of ready-made, customisable
Material 3 components — including a complete **login screen** you can drop into any app.

- Built on Material 3, Kotlin 2.3 and the latest Compose BOM
- Light / dark / follow-system themes, optional Material You dynamic colour
- Extra semantic colours (success, warning, info) and a spacing scale
- Every text label is overridable, so components can be translated
- Accessibility built in: labelled touch targets, headings, live regions and autofill hints

## Components

| Group | Components |
|---|---|
| Theme | `MufasaTheme`, `MufasaTheme.colorScheme / extendedColors / typography / shapes / spacing`, `MufasaColorPalette` |
| Buttons | `MufasaButton` (Primary, Secondary, Tonal, Outlined, Text, Destructive · Small/Medium/Large · loading state), `MufasaIconButton`, `MufasaFloatingActionButton`, `MufasaExtendedFloatingActionButton` |
| Inputs | `MufasaTextField` (outlined / filled), `MufasaPasswordTextField`, `MufasaSearchField`, `MufasaOtpTextField`, `MufasaDropdownField`, `MufasaDatePickerDialog` |
| Selection | `MufasaCheckbox`, `MufasaRadioButton`, `MufasaRadioGroup`, `MufasaSwitch`, `MufasaFilterChip`, `MufasaAssistChip`, `MufasaSegmentedButtonRow`, `MufasaSlider`, `MufasaRangeSlider` |
| Feedback | `MufasaAlertDialog`, `MufasaDialog`, `MufasaBanner`, `MufasaSnackbarHost`, `MufasaCircularProgressIndicator`, `MufasaLinearProgressIndicator`, `MufasaFullScreenLoader`, `MufasaSkeleton`, `MufasaEmptyState` |
| Navigation | `MufasaTopAppBar` (small / center / medium / large), `MufasaBottomNavigationBar`, `MufasaNavigationRail`, `MufasaModalNavigationDrawer`, `MufasaPermanentNavigationDrawer`, `MufasaTabRow` |
| Layout | `MufasaCard` (filled / elevated / outlined), `MufasaListItem`, `MufasaSectionHeader`, `MufasaDivider`, `MufasaBottomSheet`, `MufasaPullToRefreshBox` |
| Display | `MufasaAvatar` (image URL with initials fallback), `MufasaStatusBadge`, `MufasaBadgedIcon`, `MufasaIconContainer` |
| Auth | `MufasaLoginScreen`, `MufasaLoginForm`, `rememberMufasaLoginFormState`, `MufasaValidators`, `MufasaLoginStrings` |

The `app` module is a sample: it opens on the login screen (demo password `mufasa123`)
and then shows a catalogue of every component.

## Using Mufasa in another project

Mufasa is published to Maven Central as `io.github.brandyodhiambo:mufasa-design-system`.

### Option 0 — Maven Central

```kotlin
dependencies {
    implementation("io.github.brandyodhiambo:mufasa-design-system:2.0.0")
}
```

Releasing a new version: create a GitHub release tagged `vX.Y.Z`; the Publish workflow uploads it.
To publish from your machine instead, put `mavenCentralUsername`, `mavenCentralPassword`,
`signingInMemoryKey` and `signingInMemoryKeyPassword` in `~/.gradle/gradle.properties` and run:

```bash
./gradlew :MufasaDesignSystem:publishAndReleaseToMavenCentral --no-configuration-cache
```

### Option A — test locally with Maven Local (no GitHub release needed)

1. In this repo run:

   ```bash
   ./gradlew :MufasaDesignSystem:publishToMavenLocal
   ```

2. In the other project's `settings.gradle.kts`, add `mavenLocal()`:

   ```kotlin
   dependencyResolutionManagement {
       repositories {
           google()
           mavenCentral()
           mavenLocal()
       }
   }
   ```

3. Add the dependency to the app module:

   ```kotlin
   dependencies {
       implementation("io.github.brandyodhiambo:mufasa-design-system:2.0.0")
   }
   ```

Re-run step 1 whenever you change the library.

### Option B — JitPack (after pushing a tag / GitHub release)

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

// app/build.gradle.kts
dependencies {
    implementation("com.github.brandyodhiambo:Mufasa:<tag>")
}
```

Replace `<tag>` with a release tag such as `v2.0.0`. JitPack builds the tag the first time
someone requests it; you can trigger and watch the build at
[jitpack.io/#brandyodhiambo/Mufasa](https://jitpack.io/#brandyodhiambo/Mufasa).

### Requirements

- `minSdk` 24 or higher
- Kotlin Compose compiler plugin (`org.jetbrains.kotlin.plugin.compose`) enabled
- Java 17

Compose UI, Foundation and Material 3 come in transitively, so you don't need to add them yourself.

## Quick start: the login screen

```kotlin
import com.brandyodhiambo.mufasa.designsystem.components.auth.MufasaLoginScreen
import com.brandyodhiambo.mufasa.designsystem.theme.MufasaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MufasaTheme {
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                MufasaLoginScreen(
                    onLoginClick = { credentials ->
                        viewModel.login(credentials.identifier, credentials.password, credentials.rememberMe)
                    },
                    isLoading = uiState.isLoading,
                    errorMessage = uiState.errorMessage,
                    onForgotPasswordClick = { /* navigate */ },
                    onSignUpClick = { /* navigate */ },
                )
            }
        }
    }
}
```

The screen validates input before calling `onLoginClick` and never talks to a backend —
your app decides how to authenticate. Optional parts only appear when you pass them:

| Parameter | Effect |
|---|---|
| `identifierType` | `Email` (default), `Username` or `PhoneNumber` — sets keyboard, icon, autofill and validation |
| `logo` | Composable shown above the title |
| `onForgotPasswordClick` | Shows "Forgot password?" |
| `onSignUpClick` | Shows "Don't have an account? Sign up" |
| `onBiometricLoginClick` | Shows a "Sign in with biometrics" button (wire it to `androidx.biometric`) |
| `socialLoginOptions` + `onSocialLoginClick` | Shows "Continue with …" buttons; pass your own provider logos |
| `strings` | `MufasaLoginStrings(...)` to rename or translate any text |
| `identifierValidator`, `passwordValidator` | Custom rules, e.g. `MufasaValidators.allOf(required(), minLength(8))` |

Need only the fields inside your own layout? Use `MufasaLoginForm` with the same parameters.

## Theming

```kotlin
MufasaTheme(
    themeMode = MufasaThemeMode.System,          // Light, Dark or System
    useDynamicColor = false,                     // Material You on Android 12+
    lightColorScheme = MufasaLightColorScheme.copy(primary = Color(0xFF00695C)),
    darkColorScheme = MufasaDarkColorScheme.copy(primary = Color(0xFF4DB6AC)),
    typography = MufasaTypography,
    shapes = MufasaShapes,
    spacing = MufasaSpacing(large = 20.dp),
) {
    // Read tokens anywhere inside:
    Text("Hello", color = MufasaTheme.extendedColors.success)
    Spacer(Modifier.height(MufasaTheme.spacing.large))
}
```

## Migrating from 1.x

Version 2.0 is a clean break. The package moved from `com.brandyodhiambo.mufasadesignsystem`
to `com.brandyodhiambo.mufasa.designsystem`, and components were renamed:

| 1.x | 2.0 |
|---|---|
| `MufasaAppTheme`, `Theme` | `MufasaTheme`, `MufasaThemeMode` |
| `MufasaDefaults.LightColorScheme` | `MufasaLightColorScheme` |
| `MufasaShapes(...)` data class | Material `Shapes`; default `MufasaShapes` |
| `MufasaButtonDefaults.primaryColors()` etc. | `MufasaButton(variant = MufasaButtonVariant.Primary)` |
| `ContentWithCircularIndicator` | `MufasaButton(isLoading = true, loadingText = …)` |
| `MufasaFab(variant = …)` | `MufasaFloatingActionButton(size = …)`, `MufasaExtendedFloatingActionButton` |
| `MufasaOutlinedTextField`, `MufasaTextField` | `MufasaTextField(style = Outlined / Filled)` |
| `MufasaOtpTextField(otpText, otpCount)` | `MufasaOtpTextField(otpValue, length)` |
| `MufasaDropdown` | `MufasaDropdownField` |
| `MufasaDatePicker` | `MufasaDatePickerDialog` |
| `MufasaAlert` | `MufasaAlertDialog` |
| `MufasaBottomBar`, `MufasaBottomNavItem` | `MufasaBottomNavigationBar`, `MufasaNavigationItem` |
| `MufasaModalDrawer`, `MufasaPermanentDrawer` | `MufasaModalNavigationDrawer`, `MufasaPermanentNavigationDrawer` |
| `MufasaPrimaryTabs`, `MufasaSecondaryTabs` | `MufasaTabRow(style = …)` |
| `MufasaCenteredTopAppBar` | `MufasaTopAppBar(style = CenterAligned)` |
| `MufasaListTile` | `MufasaListItem` |
| `MufasaCircularLoader`, `MufasaLinearLoader` | `MufasaCircularProgressIndicator`, `MufasaLinearProgressIndicator` |
| `MufasaEmptyStateComponent` | `MufasaEmptyState` |
| `MufasaBadge` | `MufasaStatusBadge`, `MufasaBadgedIcon` |
| `MufasaIcon` | `MufasaIconContainer` |
| `MufasaChip` | `MufasaFilterChip`, `MufasaAssistChip` |
| `MufasaSurface`, `MufasaDisplayText` | removed — use Material `Surface` / `Text` directly |

## License

Apache License 2.0
