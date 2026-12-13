import cpusim.xml.MachineReader;
import cpusim.assembler.Assembler;
import cpusim.model.Machine;
import cpusim.util.CPUSimConstants;
import cpusim.iochannel.BufferedChannel;
import java.io.File;
public class Check extends Menu {
    int pos=0;
    String[] answers={"5","6","3","5","6","4","8","0","6","10","1","2","3","2","4","9","4","17","5","7"};
    protected void emit(String s){System.out.print(s);}
    protected String input(String p){String answer=answers[pos++];System.out.println(p+answer);return answer;}
    public static void main(String[] a)throws Exception{
        ((BufferedChannel)CPUSimConstants.CONSOLE_CHANNEL).setState(new Check());
        MachineReader r=new MachineReader();
        r.parseDataFromFile(new File("Studio.cpu"));
        Machine m=r.getMachine();
        Assembler asm=new Assembler(m);
        asm.assemble(new File("Menu.a").getAbsolutePath(),0);
        m.getCodeStore().loadAssembledInstructions(asm.getAssembledInstructions(),0);
        m.execute(Machine.RunModes.COMMAND_LINE);
    }
}
