@echo off
chcp 65001 > nul
echo Compilando o projeto...
javac -encoding UTF-8 -d bin src\br\com\dio\sudoku\model\*.java src\br\com\dio\sudoku\service\*.java src\br\com\dio\sudoku\controller\*.java src\br\com\dio\sudoku\util\*.java src\br\com\dio\sudoku\Main.java
if %errorlevel% neq 0 (
    echo Erro de compilacao!
    pause
    exit /b %errorlevel%
)

echo Executando o jogo...
java -Dfile.encoding=UTF-8 -cp bin br.com.dio.sudoku.Main
pause
