# Task 3 — вариант 2: ObjWriter

Реализация модуля ObjWriter для сохранения полигональных 3D-моделей в формат OBJ.

## Что сделано
- Пакет com.cgvsu.objwriter с классом ObjWriter:
  - public static String write(Model model) — сохранение модели в текст OBJ;
  - protected static вспомогательные методы для форматирования вершин, текстурных координат, нормалей и полигонов со всеми четырьмя формами (1, 1/2, 1/2/3, 1//3) и переводом 0-based индексов в 1-based.
- Юнит-тесты JUnit 5 (ObjWriterTest.java, 19 тестов), включая round-trip проверку.
- Демонстрация в Main.java (чтение WrapHead.obj и запись в WrapHead_result.obj).
