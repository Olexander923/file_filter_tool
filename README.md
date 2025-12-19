# Стек
Java 17,Maven,Junit,Mockito


## Инструкция к запуску
1. Собрать проект командой mvn clean package/install
2. Выполнить следующие команды:

# Запуск утилиты в базовом режиме(без опций):
java -jar target/file_filter_tool.jar in1.txt in2.txt

# Запустить с функцией -о(с указанием пути для выходных файлов):
java -jar target/file_filter_tool.jar -o result in1.txt in2.txt

# Запустить с функцией -a(добавление):
java -jar target/file_filter_tool.jar -a -o result in1.txt in2.txt

# Запустить с функцией -s(краткая статистика):
java -jar target/file_filter_tool.jar -s -o result in1.txt in2.txt (результат в консоль)

# Запустить с функцией -f(полна статистика статистика):
java -jar target/file_filter_tool.jar -f -o result in1.txt in2.txt (результат в консоль)

# Запустить c функцией -p(c префиксом имен файлов):
java -jar target/file_filter_tool.jar -p sample_ -o result in1.txt in2.txt