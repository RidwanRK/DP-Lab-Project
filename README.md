# Racing In IUT - Design Patterns Project
## Modularized Structure for Easy Explanation

---

## 📁 Project Structure

```
src/
├── model/                          # Domain Models (Business Objects)
│   ├── car/                       # Car hierarchy
│   │   ├── Car.java              # Abstract base class
│   │   ├── Ferrari812.java       # Concrete Roadster
│   │   ├── PorscheBoxster.java   # Concrete Roadster
│   │   ├── ToyotaGR86.java       # Concrete Coupe
│   │   └── SubaruBRZ.java        # Concrete Coupe
│   │
│   ├── engine/                    # Strategy Pattern - Engine strategies
│   │   ├── Engine.java           # Strategy interface
│   │   ├── V6Engine.java         # Concrete strategy
│   │   ├── V8Engine.java         # Concrete strategy
│   │   └── V12Engine.java        # Concrete strategy
│   │
│   ├── turbocharger/             # Strategy Pattern - Turbo strategies
│   │   ├── Turbocharger.java     # Strategy interface
│   │   ├── AlpineTurbo.java      # Concrete strategy
│   │   ├── CumminsTurbo.java     # Concrete strategy
│   │   └── HoneywellTurbo.java   # Concrete strategy
│   │
│   ├── track/                     # Track hierarchy
│   │   ├── Track.java            # Abstract base class
│   │   ├── BBRaceway.java        # Concrete track
│   │   ├── BlueMoonBaySpeedway.java
│   │   └── CircuitDeSpaFrancorchamps.java
│   │
│   └── race/                      # Template Method Pattern
│       ├── Race.java             # Abstract template class
│       ├── SprintRace.java       # Concrete implementation
│       └── CircuitRace.java      # Concrete implementation
│
├── factory/                       # Factory Patterns
│   ├── car/                      # Abstract Factory Pattern
│   │   ├── CarFactory.java       # Abstract factory interface
│   │   ├── CarFactoryProducer.java  # Factory producer
│   │   ├── CoupeFactory.java     # Concrete factory
│   │   └── RoadsterFactory.java  # Concrete factory
│   │
│   ├── engine/
│   │   └── EngineFactory.java    # Simple Factory
│   │
│   ├── turbocharger/
│   │   └── TurbochargerFactory.java  # Simple Factory
│   │
│   └── track/
│       └── TrackFactory.java     # Simple Factory
│
├── decorator/                     # Decorator Pattern
│   ├── CarDecorator.java         # Abstract decorator
│   ├── ResonacNOS.java           # Concrete decorator
│   └── SemaNOS.java              # Concrete decorator
│
├── singleton/                     # Singleton Pattern
│   └── Player.java               # Singleton class
│
└── RacingInIUT.java              # Main entry point

```

---

## 🎯 Design Patterns Implemented

### 1. **Singleton Pattern** (`singleton/`)
- **Class**: `Player`
- **Purpose**: Ensures only one player instance exists throughout the game
- **Key Method**: `getInstance()`

### 2. **Abstract Factory Pattern** (`factory/car/`)
- **Producer**: `CarFactoryProducer`
- **Abstract Factory**: `CarFactory` interface
- **Concrete Factories**: `CoupeFactory`, `RoadsterFactory`
- **Purpose**: Creates families of related car objects (Coupes vs Roadsters)

### 3. **Factory Pattern** (`factory/engine/`, `factory/turbocharger/`, `factory/track/`)
- **Classes**: `EngineFactory`, `TurbochargerFactory`, `TrackFactory`
- **Purpose**: Encapsulate object creation logic for engines, turbos, and tracks

### 4. **Strategy Pattern** (`model/engine/`, `model/turbocharger/`)
- **Interfaces**: `Engine`, `Turbocharger`
- **Concrete Strategies**: V6/V8/V12 engines, Alpine/Cummins/Honeywell turbos
- **Purpose**: Allow runtime selection of algorithms (different engines/turbos)

### 5. **Decorator Pattern** (`decorator/`)
- **Abstract Decorator**: `CarDecorator`
- **Concrete Decorators**: `ResonacNOS`, `SemaNOS`
- **Purpose**: Dynamically add NOS boost functionality to cars at runtime

### 6. **Template Method Pattern** (`model/race/`)
- **Abstract Class**: `Race`
- **Concrete Classes**: `SprintRace`, `CircuitRace`
- **Purpose**: Define race algorithm skeleton, let subclasses override specific steps

---

## 🗣️ Viva Explanation Guide

### Quick Navigation Tips:

1. **Start with the Structure**:
   - Show the `src/` folder organization
   - Explain how each package represents a design pattern or domain concept

2. **Explain by Pattern**:
   - Navigate to each pattern's package
   - Show the interface/abstract class first
   - Then show concrete implementations
   - Explain the purpose and benefits

3. **Demonstrate Relationships**:
   - Show how `RacingInIUT.java` (main) uses all patterns
   - Explain the flow: Singleton → Factory → Strategy → Decorator → Template Method

4. **Code Flow Example**:
   ```
   Main Entry
      ↓
   Player (Singleton) - Get instance
      ↓
   CarFactoryProducer (Abstract Factory) - Get factory
      ↓
   CarFactory - Create car
      ↓
   EngineFactory (Factory) - Create engine
      ↓
   TurbochargerFactory (Factory) - Create turbo
      ↓
   Car.setEngine() (Strategy) - Set engine strategy
      ↓
   TrackFactory (Factory) - Create track
      ↓
   Race (Template Method) - Start race with fixed algorithm
      ↓
   CarDecorator (Decorator) - Add NOS if selected
   ```

---

## 🚀 How to Run

### Compile:
```bash
cd src
javac RacingInIUT.java
```

### Run:
```bash
java RacingInIUT
```

---

## 📝 Viva Questions & Answers Preparation

### Q: Why did you modularize the code this way?
**A**: "I organized the code by design patterns and domain concepts. Each package represents either:
- A specific design pattern (singleton, factory, decorator)
- A domain concept (model for business objects)
- This makes it easy to locate and explain each pattern independently."

### Q: How do the patterns work together?
**A**: "The patterns collaborate in the game flow:
1. Singleton manages the player state
2. Factories create all game objects
3. Strategy allows runtime customization
4. Decorator adds features dynamically
5. Template Method ensures consistent race flow"

### Q: What are the benefits of this architecture?
**A**: 
- **Modularity**: Each pattern is isolated in its package
- **Maintainability**: Easy to find and modify specific functionality
- **Extensibility**: Can add new cars, engines, tracks without modifying existing code
- **Clarity**: Clear separation of concerns

---

## 📦 Package Responsibilities

| Package | Responsibility | Pattern |
|---------|---------------|---------|
| `model.car` | Car domain objects | Inheritance |
| `model.engine` | Engine strategies | Strategy |
| `model.turbocharger` | Turbo strategies | Strategy |
| `model.track` | Track domain objects | Inheritance |
| `model.race` | Race algorithm template | Template Method |
| `factory.car` | Car object creation | Abstract Factory |
| `factory.engine` | Engine creation | Factory |
| `factory.turbocharger` | Turbo creation | Factory |
| `factory.track` | Track creation | Factory |
| `decorator` | Dynamic car enhancements | Decorator |
| `singleton` | Single player instance | Singleton |

---

## 💡 Key Points to Emphasize During Viva

1. **Clear Separation**: Each design pattern has its own dedicated package
2. **Easy Navigation**: Can quickly jump to any pattern to explain
3. **Scalability**: Adding new features (new car, engine, NOS) is straightforward
4. **Real-world Application**: Each pattern solves a specific problem in the racing game
5. **Professional Structure**: Follows Java package naming conventions

---

## 🎓 Study Tips

- Practice explaining each pattern by navigating to its package
- Be ready to show the UML-like structure in code
- Understand the relationships between packages
- Know how to modify: "If I wanted to add a new car, I would..."
- Understand the flow from main() through all patterns

---

Good luck with your viva! 🚗💨
