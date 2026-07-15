# YAGNI Principle Portfolio

A Spring Boot 4 portfolio project demonstrating a practical, tested understanding of the **YAGNI (You Aren't Gonna Need It)** principle. Four realistic scenarios each pair a "violation" (generality or infrastructure built for a requirement that was anticipated but never arrived) with a "solution" (the same behavior, built for the requirement that actually exists), backed by JUnit 5 tests that prove the two sides behave identically wherever the violation side is actually used.

## Overview

YAGNI is often summarized as "don't build it until you need it," which is true but not actionable on its own. This repository is meant to show the difference in practice: what speculative generality actually costs to carry, and what concretely gets simpler once it's removed.

Building for a future requirement that hasn't arrived creates concrete, measurable costs:

- **Unused surface area**: configuration knobs, backends, and strategies that every call site sets to the same value anyway
- **Rotting code**: speculative branches nobody exercises don't get maintained, tested, or finished — they just accumulate as a liability
- **False readiness**: a codebase that looks prepared for change is not the same as one that is actually easy to change when a real requirement shows up
- **Reading tax**: understanding the one path that matters requires first ruling out all the paths that don't

This portfolio demonstrates these costs and their solutions across four scenarios: a speculative export-configuration surface, a speculative storage-backend abstraction, a speculative plugin mechanism, and a speculative promotion-strategy dispatcher.

## Scenarios

Each scenario lives under `com.orvigas.yagni.<scenario>` and contains:

- **`violation` package**: classes built for variation that was anticipated but never used
- **`solution` package**: the same behavior scoped to the requirement that actually exists
- **Tests**: proof that the code path actually exercised behaves identically on both sides

### 1. Configuration Scenario

**Problem**: `ReportExporter` renders a report according to an `ExportOptions` record spanning four independent knobs — format (`PDF`/`CSV`/`XML`/`YAML`), compression, encryption, and locale.

**Cost**: Every real call site constructs `ExportOptions` with the same four values: `PDF`, no compression, no encryption, `en-US`. The other three formats and both processing flags exist because a multi-format requirement was anticipated, not because one ever arrived — so every reader has to understand four knobs to find the one PDF path that's actually used.

**Solution**: `PdfReportExporter` with a two-parameter `export(title, lines)` method — no options object, no format switch.

**Benefit**: The method signature says exactly what the class does. Nobody has to trace through `ExportOptions` construction to confirm which of sixteen possible combinations a given call site produces.

### 2. Persistence Scenario

**Problem**: User storage is routed through a `DataStore<T, ID>` interface, resolved by a `DataStoreFactory` that maps a `DataStoreBackend` enum (`IN_MEMORY`/`JDBC`/`MONGO`) to an implementation.

**Cost**: Every caller passes `DataStoreBackend.IN_MEMORY`. `JdbcUserStoreStub` and `MongoUserStoreStub` were scaffolded for a database migration that was anticipated and never requested — and because nothing has ever exercised them, they were never carried past a stub that throws `UnsupportedOperationException` on every method. The interface and factory add indirection in service of a backend switch that has never happened.

**Solution**: `UserStore`, a concrete class backed directly by a `Map`.

**Benefit**: There's one storage class, and it does what it says. If a real migration requirement shows up, extracting an interface at that point is a small, mechanical change — informed by an actual second backend, not a guess at what one might need.

### 3. Extensibility Scenario

**Problem**: `OrderProcessor` publishes `beforeProcess`/`afterProcess`/`onError` events through an `OrderEventBus` to any registered `OrderLifecycleListener`.

**Cost**: No listener has ever been registered by this application. The event bus and listener interface exist for third-party plugins that were anticipated and never requested, so every order pays for publishing events to an audience of nobody.

**Solution**: `OrderProcessor` validates and confirms the order directly — no bus, no listener interface.

**Benefit**: The processing logic is readable top to bottom as what it actually does, not as a sequence of broadcasts whose recipients require checking a separate registration path (which, today, is always empty).

### 4. Pricing Scenario

**Problem**: `PricingEngine` resolves a `PricingStrategy` (`FLAT_PERCENTAGE`/`BOGO`/`TIERED`/`LOYALTY_POINTS`) to a `DiscountStrategy` through `PricingStrategyResolver`.

**Cost**: Only `FLAT_PERCENTAGE` has ever been requested by the business. The other three strategies were scaffolded for promotions marketing discussed and never launched, and — like the persistence scenario's unused backends — were never finished, throwing `UnsupportedOperationException` if resolved. The strategy map and dispatch exist to route around promotion types that have never run.

**Solution**: `FlatPercentageDiscountCalculator`, a single `applyDiscount(price, percentage)` method.

**Benefit**: The one discount the business runs is one method call away, with no strategy lookup and no dead branches to rule out first.

## Quick Reference

| Scenario Aspect | Package | Problem | Violation | Solution |
|---|---|---|---|---|
| Unused configuration | `configuration` | Four-knob options object for one format ever produced | `ExportOptions` + `ReportExporter` format switch | `PdfReportExporter`, two parameters |
| Unused infrastructure | `persistence` | Backend-selectable store for a migration that never happened | `DataStore` + `DataStoreFactory` + two unfinished stubs | `UserStore` backed directly by a `Map` |
| Unused extension point | `extensibility` | Event bus and listener interface for plugins nobody wrote | `OrderEventBus` + `OrderLifecycleListener` | `OrderProcessor` calling steps directly |
| Unused strategy branches | `pricing` | Strategy-per-promotion dispatch for promotions that never launched | `PricingStrategy` + `PricingStrategyResolver` | `FlatPercentageDiscountCalculator`, one method |

## Project Structure

```
src/main/java/com/orvigas/yagni/
├── YagniPrincipleApplication.java
├── package-info.java
├── configuration/
│   ├── package-info.java
│   ├── violation/
│   │   ├── package-info.java
│   │   ├── ExportFormat.java
│   │   ├── ExportOptions.java
│   │   └── ReportExporter.java
│   └── solution/
│       ├── package-info.java
│       └── PdfReportExporter.java
├── persistence/
│   ├── package-info.java
│   ├── violation/
│   │   ├── package-info.java
│   │   ├── User.java
│   │   ├── DataStore.java
│   │   ├── DataStoreBackend.java
│   │   ├── InMemoryUserStore.java
│   │   ├── JdbcUserStoreStub.java
│   │   ├── MongoUserStoreStub.java
│   │   └── DataStoreFactory.java
│   └── solution/
│       ├── package-info.java
│       ├── User.java
│       └── UserStore.java
├── extensibility/
│   ├── package-info.java
│   ├── violation/
│   │   ├── package-info.java
│   │   ├── Order.java
│   │   ├── OrderLifecycleListener.java
│   │   ├── OrderEventBus.java
│   │   └── OrderProcessor.java
│   └── solution/
│       ├── package-info.java
│       ├── Order.java
│       └── OrderProcessor.java
└── pricing/
    ├── package-info.java
    ├── violation/
    │   ├── package-info.java
    │   ├── PricingStrategy.java
    │   ├── DiscountStrategy.java
    │   ├── PricingStrategyResolver.java
    │   └── PricingEngine.java
    └── solution/
        ├── package-info.java
        └── FlatPercentageDiscountCalculator.java

src/main/resources/
└── application.yml

src/test/java/com/orvigas/yagni/
├── YagniPrincipleApplicationTests.java
├── configuration/
│   ├── violation/ReportExporterTest.java
│   └── solution/PdfReportExporterTest.java
├── persistence/
│   ├── violation/DataStoreFactoryTest.java
│   └── solution/UserStoreTest.java
├── extensibility/
│   ├── violation/OrderProcessorTest.java
│   └── solution/OrderProcessorTest.java
└── pricing/
    ├── violation/PricingEngineTest.java
    └── solution/FlatPercentageDiscountCalculatorTest.java
```

## Technology Stack

- **Java**: 21 LTS
- **Spring Boot**: 4.1.0
- **Build**: Maven 3.8+
- **Testing**: JUnit 5 (Jupiter), AssertJ
- **Code Coverage**: JaCoCo 0.8.12

## Quick Start

### Prerequisites

- Java 21+
- Maven 3.8+

### Build

```bash
mvn clean package
```

### Run Tests

```bash
mvn test
```

### Run Specific Test

```bash
mvn test -Dtest=PricingEngineTest
mvn test -Dtest=FlatPercentageDiscountCalculatorTest#appliesTheSameDiscountAsTheStrategyBasedEngine
```

### Generate Coverage Report

```bash
mvn clean test jacoco:report
open target/site/jacoco/index.html
```

### Run Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`. To check health:

```bash
curl http://localhost:8080/actuator/health
```

## Design Philosophy

- **No External Infrastructure**: Every scenario is self-contained plain Java — no database, broker, or network call. Focus stays on the YAGNI principle itself.
- **The Used Path Works Fully**: Wherever a violation class is actually reachable by a real call site (PDF export, in-memory storage, unregistered event bus, flat-percentage pricing), it works correctly. The unused branches — extra formats, unfinished backends, unregistered listeners, unlaunched strategies — are the point being demonstrated, not a shortcut.
- **Behavior Parity as Evidence**: Solution tests exercise the same cases as the violation side's actual usage, proving the trim changed nothing observable.
- **Complete Documentation**: Every class includes Javadoc explaining its role in the scenario, cross-referencing its counterpart, and naming what was anticipated but never arrived.

## Key Takeaways

1. **Unused generality has a maintenance cost even when nobody calls it**: dead branches still have to be read, still show up in code review, and still get carried forward in every refactor.
2. **Speculative code doesn't get finished — it rots**: the persistence and pricing scenarios show unfinished stubs that throw `UnsupportedOperationException`; nothing exercises them, so nothing pressures them toward correctness.
3. **Interfaces, factories, and event buses all earn their cost only once real variation exists**: one backend, one strategy, and zero plugin authors don't justify the machinery built for many.
4. **A working "just in case" path isn't free just because it works**: the configuration and extensibility scenarios show fully functional generality that still costs readers time to rule out.
5. **Removing speculative generality is a design decision, not neglect**: every solution here required recognizing which anticipated requirement had never actually shown up.
6. **YAGNI and KISS reinforce each other**: where KISS asks whether a pattern is justified by the problem's current shape, YAGNI asks whether the problem itself has actually shown up yet.

## Testing Strategy

- **Violation tests**: prove the code path a real caller would take produces correct output, and — where the anti-pattern includes unfinished branches — prove those branches are in fact unfinished (`UnsupportedOperationException`).
- **Solution tests**: exercise the same cases as the violation side's real usage, so passing both is direct evidence the trim is behavior-preserving.
- **Parameterized cases**: the pricing scenario runs an identical price/percentage table against both the strategy-dispatched and the direct calculation.
- **No mocking, no infrastructure**: every test instantiates a plain class and asserts on its return value.

## Author

Orlando Villegas (orvigas@gmail.com)

## License

This is a portfolio project for educational purposes.
