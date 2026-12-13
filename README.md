# MicroCore-16

A 16-bit microprogrammed processor in CPU Sim with 22 instructions, a descending stack and register-indirect addressing. An assembly calculator runs on the processor. A separate Logisim Evolution circuit demonstrates the register datapath and eight ALU operations.

![Logisim ALU showing the live product and a saved sum](Logisim/Preview.png)

## Run the calculator

1. Install CPU Sim 4.0.11 with its dependencies and Java 8 with JavaFX. Copy the entire [MicroMenu](MicroMenu) folder inside the CPU Sim folder, alongside CPUSim-4.0.11.jar.
2. Open MicroMenu.jar. The launcher loads [Studio.cpu](MicroMenu/Studio.cpu) and [Menu.a](MicroMenu/Menu.a). It formats console text while the simulated processor executes the assembly.
3. Select Menu.a and choose **Execute → Clear, Assemble, Load & Run**. Press Return after each number.

| Enter in order | Operation | Expected result |
|---|---|---|
| 3, 12, 5 | Multiply | 60 |
| 5, 6 | Factorial | 720 |
| 6, 10 | Fibonacci | 55 |
| 7 | Exit | RAM[1000] retains 55 |

[Calculator screenshot](Evidence/Calculator.webp) · [Scripted session](MicroMenu/Session.txt) · [Launcher source](MicroMenu/source) · [Build instructions](MicroMenu/ReadMe.txt)

## Explore the processor

The four 16-bit registers R0–R3 share 4,096 words of memory with the program through load and store instructions. PC, MAR and SP each use 12 bits. The [fetch sequence](Evidence/Fetch.webp) reads an instruction word, advances PC and decodes IR.

| Group | Instructions |
|---|---|
| Data movement | MOV, LOAD, STORE, LDI, STI |
| Arithmetic and comparison | ADD, SUB, MUL, DIV, CMP |
| Logic | AND, OR, NOT |
| Control | JMP, JZ, JN, HALT |
| Stack | PUSH, POP |
| Console | IN, OUT, PUTC |

Compare the [ADD encoding](Evidence/Encoding.webp) with its [execution steps](Evidence/Add.webp). The two register fields use two bits each. The remaining eight bits after those fields are unused for ADD.

## Run individual tests

Open the standard CPU Sim application, load MicroMenu/Studio.cpu as the machine and open a file from [Tests](Tests) as text. Clear, assemble, load and run each program separately.

| Program | Expected decimal output | Check |
|---|---|---|
| First.a | 30 | Addition and memory |
| Logic.a | 2, 7, -8 | AND, OR, NOT |
| Branches.a | 2, 9 | Conditional jumps |
| Stack.a | 20, 10 | [Last in, first out](Evidence/Stack.webp) |
| Pointer.a | 75, 75 | [RAM address 200](Evidence/Pointer.webp) |
| Wrap.a | 0 | 16-bit wraparound |
| FinalDemo.a | 5, 9, 12, 14, 15, 15 | Running sum and memory readback |
| Multiply.a | 60 | Enter 12 then 5 |

[Push](Evidence/Push.webp) decrements SP before writing. [Pop](Evidence/Pop.webp) reads before incrementing SP. Starting at zero, the first push writes address 4095. Programs must avoid stack collisions. [LDI](Evidence/LoadIndirect.webp) and [STI](Evidence/StoreIndirect.webp) use the low 12 bits of a register as the memory address.

## Run the hardware demonstration

Open [MicroCore16-Toolbar.circ](Logisim/MicroCore16-Toolbar.circ) in Logisim Evolution 5.1.0. Follow the [manual controls](Logisim/Demo.md) to compare a saved sum with a live product. The circuit operates independently of CPU Sim. Its selector codes are local to the circuit.

[64 recorded test cases](Logisim/Results.txt) · [Java test bench](Logisim/Bench.java)
