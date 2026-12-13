MicroCore-16 | Console menu for CPU Sim 4.0.11

1. Quit CPU Sim. Put the whole MicroMenu folder inside the existing CPUSim4.0.11 folder.
   The expected locations are
   CPUSim4.0.11/CPUSim-4.0.11.jar
   CPUSim4.0.11/MicroMenu/MicroMenu.jar
   Leave the other original CPU Sim JARs in place.
2. Double-click MicroMenu.jar using the Java 8 runtime with JavaFX that runs CPU Sim.
   If needed, from a Terminal in the CPUSim4.0.11 folder run
   java -jar MicroMenu/MicroMenu.jar
3. Select Menu.a and choose Execute > Clear, assemble, load & run.
   If the files did not open, open Studio.cpu as machine and Menu.a as text from MicroMenu.
   Drag the console divider upward to show 15 or more lines.
4. Enter 5 then 6, pressing Return each time. Expect 720. Try 3 then 5 then 6 for 30.
   Choose 7 to end. For other projects quit and reopen the ordinary simulator.

The menu is printed by Menu.a. MicroMenu.jar is an optional Java display adapter
that uses CPU Sim's console channel for this session only. It interprets PUTC 124
as line end and PUTC 126 as prompt end. OUT prints numeric results.
The calculator runs on the unchanged Studio.cpu. Neither the launcher nor the
assembly edits the simulator files. Opening Menu.a in plain CPU Sim will still
produce one character per line.

Use signed decimal integers from -32768 through 32767. Results wrap to 16 bits.
Integer division truncates toward zero. Factorial accepts 0-7, Fibonacci 0-23.
Session.txt is a scripted test transcript using the CPU Sim engine with a test
console in place of JavaFX. It is not a Mac screenshot. Java source is included.
To rebuild on a Java 8 JDK with JavaFX from this directory use
javac -cp "../*" -d . source/Menu.java source/Check.java
java -cp ".:../*" Check
To repackage Menu.class, use the original MicroMenu.jar manifest with
Main-Class set to Menu and Class-Path set to ../CPUSim-4.0.11.jar.
