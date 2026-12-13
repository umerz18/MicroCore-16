# MicroCore-16 | Logisim demonstration

Open MicroCore16-Toolbar.circ in Logisim Evolution 5.1.0. This is a standalone, register-based ALU. CPU Sim runs the complete processor and assembly programs. The two simulators do not exchange live data.

## One-minute demonstration

Use the hand tool. Leave automatic ticks off. Cancel any clock selection prompt. Keep RESET low. Pulse means click the control from 0 to 1 and back to 0. LOAD and SAVE are separate manual clock inputs triggered on rising edges. No automatic clock ticks are required.

1. Start with A = 0006 and B = 0003. With OP = 0, pulse LOAD. The operand registers capture both values. LIVE and the four hexadecimal digits show 0009.
2. Pulse SAVE. The result register now holds 0009. Select the OP pin and type 6. LIVE changes to 0012 (18 in decimal). SAVED stays at 0009. This shows how storage differs from the live calculation.
3. Change OP to 5. FFF9 is the 16-bit representation of −7. N lights up.
4. Set A to FFFF, B to 0001 and OP to 0. Pulse LOAD. The sum is 10000 in hexadecimal. The low 16 bits are 0000, so Z and C light together.
5. Set RESET to 1, then back to 0. The three registers clear. Input pins and OP keep their settings. With OP set to NOT, cleared inputs still produce FFFF.

## Operation selector

| OP | Function | Result with A=6, B=3 (hex) |
|---|---|---|
| 0 | A + B | 0009 |
| 1 | A − B | 0003 |
| 2 | A AND B | 0002 |
| 3 | A OR B | 0007 |
| 4 | A XOR B | 0005 |
| 5 | NOT A | FFF9 |
| 6 | A × B, low 16 bits | 0012 |
| 7 | Pass B unchanged | 0003 |

The multiplexer selects one of eight parallel paths. Z means zero, N means the most significant bit is 1, and C means carry out on addition only. LEDs follow LIVE. OP values belong to this circuit and are distinct from the CPU Sim instruction encodings.

## Verification

Results.txt lists hexadecimal operands, selector, live result and flags in Z N C order. The Java bench uses the Logisim Evolution 5.1.0 simulation engine and checks the pins, four display inputs, flag signals, load, save, hold and reset. Preview.png is rendered from that engine after step 2. Bench.java is optional. No additional Java installation is needed to open the circuit in the Mac app.
