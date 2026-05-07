# Library Serialization Lab

Лабораторна робота №2.

## Тема

Облік читачів та книг у бібліотеці з використанням різних стратегій серіалізації Java.

## Реалізовано

1. Версія 1: усі класи реалізують `Serializable`.
2. Версія 2: класи `Author`, `Book`, `Reader` не реалізують `Serializable`, але система все одно зберігається через ручну серіалізацію в `Library`.
3. Версія 3: класи реалізують `Externalizable`.

## Запуск основної версії

```bash
mvn compile exec:java -Dexec.mainClass="lab2.v1.MainV1"
```

## Запуск демонстрації всіх трьох версій

```bash
mvn compile exec:java -Dexec.mainClass="lab2.AllVersionsDemo"
```

В IntelliJ IDEA можна запустити класи `MainV1` або `AllVersionsDemo` через зелений трикутник біля методу `main`.
