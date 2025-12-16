# KLox

This is a reimplementation (WIP) of the Robert Nystrom's [Lox programming language](http://craftinginterpreters.com/contents.html) interpreter.


To build the project and run the interpreter you would need to install JDK v25.

## Running the interpreter

To start the REPL run:
```
    ./gradlew shadowJar
    java -jar ./build/libs/klox.jar
```

Lox grammar could be found here: http://craftinginterpreters.com/appendix-i.html