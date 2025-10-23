# Banking App — Variant 4 (Local In‑Memory Store, Facade + Decorator)

Простой консольный проект на Java без сторонних библиотек:
- **Local store**: InMemoryAccountRepository (карта в памяти).
- **Facade**: `BankingFacade` — единая «входная точка» для операций.
- **Decorator**: `LoggingAccountRepository` — добавляет логирование к репозиторию без изменения основной логики.

## Структура
```
src/com/example/bank/
  Main.java
  domain/
    Account.java
    BaseAccount.java
    CheckingAccount.java
    SavingsAccount.java
  repo/
    AccountRepository.java
    InMemoryAccountRepository.java
    AccountRepositoryDecorator.java
    LoggingAccountRepository.java
  service/
    InvestmentService.java
  facade/
    BankingFacade.java
```

## Сборка и запуск (javac/java)
```bash
cd banking_local_store_v4
javac -d out $(find src -name "*.java")
java -cp out com.example.bank.Main
```

## Замечания
- Вклады/инвестиции разрешены только для `SavingsAccount`. Для других типов будет `UnsupportedOperationException`.
- Денежные операции на `BigDecimal` (точность 2 знака) с проверками.
```
# SDPassignment5
