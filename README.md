# matrix-functions-java

[English](#english) | [Русский](#русский)

---

## English

A small Java program that builds a table of numbers (a matrix with 10 rows and 15 columns) and prints it. Each number is calculated from a math formula.

### How it works

1. An array `v` gets 10 numbers: it starts at 24 and goes down by 2 each time (24, 22, 20, ... 6).
2. An array `x` gets 15 random numbers between -15 and 13.
3. For every pair `v[i]` and `x[j]` the program calculates one element of the matrix. The formula depends on the value of `v[i]`:
   - if `v` is 20: `atan(cos(x)^2)`
   - if `v` is 10, 12, 14, 16 or 18: cube root of `atan((x - 1) / 28)`
   - for all other values, a longer formula:

```
base = asin(((x - 1) / 28)^2)
e1   = cbrt(4 * (1/4 - x))
e2   = asin(cos((cbrt(x) / 2)^2)) / (3/4 - tan(tan(tan(x))))
result = (base^e1)^e2
```

4. The matrix is printed row by row. Every number takes 10 places and has 5 digits after the point.

### Run

```
javac Main.java
java Main
```

`javac` compiles the code, `java` runs it. You need a JDK installed.

### Notes

- The numbers in `x` are random, so the result is different every time you run the program.
- `v[i]` only chooses the formula. That is why all rows with the same formula look the same.
- The power function can give very big numbers, so some values in the table are huge.

---

## Русский

Небольшая программа на Java, которая строит таблицу чисел (матрицу из 10 строк и 15 столбцов) и выводит её. Каждое число считается по математической формуле.

### Как это работает

1. В массив `v` записывается 10 чисел: он начинается с 24 и каждый раз уменьшается на 2 (24, 22, 20, ... 6).
2. В массив `x` записывается 15 случайных чисел от -15 до 13.
3. Для каждой пары `v[i]` и `x[j]` программа считает один элемент матрицы. Формула зависит от значения `v[i]`:
   - если `v` равно 20: `atan(cos(x)^2)`
   - если `v` равно 10, 12, 14, 16 или 18: кубический корень из `atan((x - 1) / 28)`
   - для всех остальных значений более длинная формула:

```
base = asin(((x - 1) / 28)^2)
e1   = cbrt(4 * (1/4 - x))
e2   = asin(cos((cbrt(x) / 2)^2)) / (3/4 - tan(tan(tan(x))))
result = (base^e1)^e2
```

4. Матрица выводится по строкам. Каждое число занимает 10 позиций и имеет 5 знаков после запятой.

### Запуск

```
javac Main.java
java Main
```

`javac` компилирует код, `java` запускает его. Нужен установленный JDK.

### Заметки

- Числа в `x` случайные, поэтому при каждом запуске результат разный.
- `v[i]` только выбирает формулу. Поэтому все строки с одной и той же формулой выглядят одинаково.
- Степенная функция может давать очень большие числа, поэтому часть значений в таблице огромная.
