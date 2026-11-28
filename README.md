# АиСД · Блок 5

Практические работы по дисциплине «Введение в алгоритмы и структуры данных систем реального времени».

**РТУ МИРЭА · КВБО-11-25 · Дубовецкий А. Х.**

## Задания

| Работа | Что реализовано | Точка входа |
| --- | --- | --- |
| [Практика 22](src/practice22) | [Задание 1](src/practice22/task1) — RPN-калькулятор на стеке и проверки. [Задание 2](src/practice22/task2) — окно Swing по MVC. | [CalculatorConsole.java](src/practice22/task1/CalculatorConsole.java), [CalculatorApp.java](src/practice22/task2/CalculatorApp.java) |
| [Практика 23](src/practice23) | [Задание 1](src/practice23/task1) — циклические очереди на массиве. [Задание 2](src/practice23/task2) — очередь на связанном списке. | [QueueDemo.java](src/practice23/QueueDemo.java), [QueueTest.java](src/practice23/QueueTest.java) |
| [Практика 24](src/practice24) | Фабрики комплексных чисел и стульев, каркас редактора с созданием, открытием и сохранением текстового документа. | [ComplexFactoryTest.java](src/practice24/task1/ComplexFactoryTest.java), [ChairFactoryTest.java](src/practice24/task2/ChairFactoryTest.java), [EditorApp.java](src/practice24/task3/EditorApp.java) |

## Запуск в IntelliJ IDEA

1. Откройте корневую папку проекта `blok5` и выберите установленный JDK в настройках проекта.
2. В списке конфигураций выберите задание из папки **«Практика 22»**, **«Практика 23»** или **«Практика 24»** и запустите программу.

В калькуляторе числа и операции разделяются пробелами, например `2 3 +`. В редакторе используйте меню **File → New / Open / Save / Exit**.

## Запуск из терминала

В корне проекта скомпилируйте задания.

```sh
javac -encoding UTF-8 -d out src/practice23/*.java src/practice*/task*/*.java
```

Запустите нужный класс, например калькулятор или редактор.

```sh
java -cp out practice22.task2.CalculatorApp
java -cp out practice24.task3.EditorApp
```

Контракты и инварианты очередей записаны в файле [«Контракты очередей»](%D0%9A%D0%BE%D0%BD%D1%82%D1%80%D0%B0%D0%BA%D1%82%D1%8B%20%D0%BE%D1%87%D0%B5%D1%80%D0%B5%D0%B4%D0%B5%D0%B9.txt).
