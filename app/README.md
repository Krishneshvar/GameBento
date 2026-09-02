## Structure

```
com.gamebento.app/
│
├── 📂 core/                               # THE ARCADE SHELL ENGINE
│   ├── 📂 contract/                       # Core system definitions
│   │   ├── 📄 GameContract.kt             # Interface implemented by all game engines
│   │   ├── 📄 GameLifecycleState.kt       # Enum: INITIALIZING, RUNNING, PAUSED, etc.
│   │   └── 📄 GameSaveState.kt            # Base serialization protocol for game states
│   │
│   ├── 📂 prng/                           # Centralized seed & generation systems
│   │   ├── 📄 DeterministicRng.kt         # Custom Mulberry32 / Xoshiro core
│   │   └── 📄 SeedEncoder.kt              # Seed hashing and sharing utilities
│   │
│   ├── 📂 hardware/                       # Physical system wrappers
│   │   ├── 📄 AudioManager.kt             # Low-latency SoundPool controller
│   │   ├── 📄 HapticController.kt         # Haptic feedback & fallback vibration engine
│   │   ├── 📄 WakeLockManager.kt          # Keeps screen awake during active inputs
│   │   └── 📄 ThermalObserver.kt          # Mitigates performance throttling
│   │
│   ├── 📂 storage/                        # Centralized local persistence
│   │   ├── 📂 db/                         # Room Database infrastructure
│   │   │   ├── 📄 BentoDatabase.kt        # Primary SQLite access layer
│   │   │   ├── 📂 dao/                    # ScoreDao, GameStateDao, AchievementDao
│   │   │   └── 📂 entity/                 # Polymorphic GameSaveEntity, HighScoreEntity
│   │   ├── 📂 datastore/                  # User settings preferences engine
│   │   └── 📂 security/                   # Android Keystore checksum / salt generation
│   │
│   └── 📂 diagnostics/                    # Production observability utilities
│       ├── 📄 LocalLogRotator.kt          # Internal log wrapper capped to 5MB
│       ├── 📄 CrashBoundary.kt            # Global error interception layout
│       └── 📄 BugReportExporter.kt        # Exports debug logs to Markdown file
│   
├── 📂 games/                              # ISOLATED INDEPENDEPENDENT GAMES
│   ├── 📂 sudoku/
│   │   ├── 📂 data/                       # [NEW] Optional game repositories or assets
│   │   │   └── 📄 SudokuRepository.kt     # Fetches/saves puzzle runs via Core Storage
│   │   ├── 📂 domain/                     # Pure logic and puzzle calculations (No Android dependencies)
│   │   │   ├── 📂 model/                  # SudokuBoard, Cell, Difficulty
│   │   │   └── 📂 engine/                 # SudokuGenerator(seed, prng), SudokuSolver
│   │   ├── 📂 presentation/               # MVVM Layer for Sudoku
│   │   │   ├── 📄 SudokuViewModel.kt      # Manages undo history stacks and timers
│   │   │   ├── 📄 SudokuUiState.kt        # Immutable snapshot of the entire game screen
│   │   │   └── 📂 view/                   # Composable layout components (SudokuScreen.kt)
│   │   └── 📂 di/                         # Dependency Injection setup
│   │       └── 📄 SudokuModule.kt         # Integrates Sudoku into Core's GameContract registry
│   │
│   └── 📂 wordle/                         # (Follows identical Clean Architecture rules)
│       ├── 📂 data/                       # Handles word file processing
│       │   └── 📄 WordleRepository.kt     # Streams localized text files from raw assets
│       ├── 📂 domain/                     # Validates inputs and scores board matrices
│       └── 📂 presentation/               # WordleViewModel, WordleUiState, WordleScreen.kt
│
├── 📂 presentation/                       # ROOT APPLICATION CONTAINER & NAV UI
│   ├── 📄 MainActivity.kt                 # Single-Activity core entry point
│   │
│   ├── 📂 navigation/                     # App-wide visual mapping
│   │   ├── 📄 BentoNavGraph.kt            # Standard Compose back-stack transitions
│   │   └── 📄 NavArguments.kt             # Explicit configuration definitions (e.g. passing Seeds)
│   │
│   ├── 📂 hub/                            # Universal Home / Arcade selection hub
│   │   ├── 📄 HubViewModel.kt             # Tracks total play times and collects achievements
│   │   ├── 📄 HubUiState.kt               # Active layout states for the homepage
│   │   └── 📂 view/                       # Composable structures (HubScreen.kt, DashboardGrid.kt)
│   │
│   └── 📂 runner/                         # Universal Game Launcher Environment
│       ├── 📄 GameRunnerViewModel.kt      # Attaches game life-cycles to hardware services
│       ├── 📄 GameRunnerUiState.kt        # Overlay layers (Universal Pause Menu, Crash Views)
│       └── 📂 view/                       # Composable layout container (GameRunnerScreen.kt)
│   
└── 📂 ui/                             # APPLICATION DESIGN SYSTEM (Common UI Elements)
    ├── 📂 theme/                      # Styling rules (Color.kt, Type.kt, Theme.kt)
    ├── 📂 components/                 # Reusable blocks (BentoCard, SoftButton, PauseDialog)
    └── 📂 mascot/                     # Standardized animations ("Bit" Canvas/Lottie engine)
```
