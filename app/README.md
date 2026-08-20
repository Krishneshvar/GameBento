## Structure

```
com.gamebento.app/
├── core/                               # THE SHELL ENGINE & SYSTEM SERVICES
│   ├── contract/                       # Strict Game Interfaces & Lifecycle Hooks
│   │   ├── GameContract.kt             # Interface all games must implement
│   │   ├── GameLifecycleState.kt       # Enum: INITIALIZING, RUNNING, PAUSED, TERMINATED
│   │   └── GameSaveState.kt            # Base class / interface for serializable states
│   │
│   ├── prng/                           # Deterministic Seed & Randomness Core
│   │   ├── DeterministicRng.kt         # Mulberry32 / Xoshiro implementation
│   │   └── SeedEncoder.kt              # Deep link parsing & version pinning
│   │
│   ├── hardware/                       # Hardware & OS Managers
│   │   ├── AudioManager.kt             # SoundPool wrapper with audio-focus listening
│   │   ├── HapticController.kt         # VibrationEffect wrapper with fallbacks
│   │   ├── WakeLockManager.kt          # Screen wake-lock management during gameplay
│   │   └── ThermalObserver.kt          # PowerManager thermal listener (drops target FPS)
│   │
│   ├── storage/                        # Persistence Layer
│   │   ├── db/                         # Room Database (Schema, DAOs, Migrations)
│   │   │   ├── BentoDatabase.kt
│   │   │   ├── dao/                    # ScoreDao, GameStateDao, AchievementDao
│   │   │   └── entity/                 # GameSaveEntity, HighScoreEntity
│   │   ├── datastore/                  # Preferences DataStore (Themes, Haptics, Volume)
│   │   └── security/                   # Android Keystore & Salt-Hash Checksum Guard
│   │
│   ├── diagnostics/                    # Offline Logging & Performance
│   │   ├── LocalLogRotator.kt          # Capped 5MB file logger in internal cache
│   │   ├── CrashBoundary.kt            # UncaughtExceptionHandler / Compose ErrorBoundary
│   │   └── BugReportExporter.kt        # Compiles device specs & logs into Markdown
│   │
│   └── ui/                             # Shell Design System (Soft UI / Claymorphism)
│       ├── theme/                      # Color.kt (Electric Indigo, Mint Burst), Typography.kt
│       ├── components/                 # BentoCard, SoftButton, PauseDialog, HubGrid
│       └── mascot/                     # "Bit" Lottie / Compose Canvas animations & state
│
├── games/                              # GAME MODULES (Strictly Decoupled)
│   ├── sudoku/
│   │   ├── domain/                     # Pure Kotlin PCG algorithms, grid solver, validation
│   │   │   ├── model/                  # SudokuBoard, Cell, Difficulty
│   │   │   └── engine/                 # SudokuGenerator(seed, prng)
│   │   ├── presentation/               # MVVM Presentation
│   │   │   ├── SudokuViewModel.kt      # Manages timer, cell selection, undo stack
│   │   │   ├── SudokuUiState.kt        # Immutable UI state data class
│   │   │   └── ui/                     # SudokuScreen.kt, SudokuGridCanvas.kt
│   │   └── SudokuModule.kt             # Registers Sudoku into the GameContract registry
│   │
│   ├── minesweeper/
│   │   ├── domain/                     # Mine placement, flood-fill algorithm
│   │   ├── presentation/               # MinesweeperViewModel, MinesweeperUiState, UI
│   │   └── MinesweeperModule.kt
│   │
│   └── wordle/                         # (Follows the identical Clean/MVVM structure)
│
└── presentation/                       # TOP-LEVEL SHELL NAVIGATION & HUB
    ├── MainActivity.kt                 # Single-activity host
    ├── navigation/                     # Navigation Compose / Back-stack interceptors
    ├── hub/                            # Main Dashboard (Game selector, stats summary)
    │   ├── HubViewModel.kt
    │   └── HubScreen.kt
    └── runner/                         # Sandboxed Game Container Screen
    ├── GameRunnerViewModel.kt
    └── GameRunnerScreen.kt
```
