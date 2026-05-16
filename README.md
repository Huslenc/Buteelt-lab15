# Lab 15 — Git Workflow + GitHub Actions CI/CD

**F.CSM311 Программ хангамжийн бүтээлт**

## Ажиллуулах заавар

### Локал орчинд тест ажиллуулах

```bash
mvn -B clean verify
```

### Coverage тайлан харах

```
target/site/jacoco/index.html
```

## Бүтэц

```
├── .github/
│   ├── dependabot.yml          # Бонус: автомат dependency update
│   └── workflows/
│       ├── ci.yml              # Matrix build (Java 17 + 21) + JaCoCo
│       └── release.yml         # Бонус: tag-ээр release үүсгэх
├── src/
│   ├── main/java/lab/
│   │   ├── Calculator.java     # Нэмэх, хасах, үржих, хуваах
│   │   └── StringUtils.java    # reverse, isBlank, capitalize
│   └── test/java/lab/
│       ├── CalculatorTest.java
│       └── StringUtilsTest.java
└── pom.xml                     # JaCoCo ≥ 70% gate
```

## Branch дүрэм

- `main` — шууд push хориотой (branch protection)
- `feature/*` — PR-ээр нэгтгэнэ, 1 approve + CI ногоон шаардлагатай

## CI Checks

| Check | Тайлбар |
|-------|---------|
| `build-test (17)` | Java 17-д тест + coverage шалгана |
| `build-test (21)` | Java 21-д тест + coverage шалгана |
