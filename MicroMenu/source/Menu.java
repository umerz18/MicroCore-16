import cpusim.iochannel.BufferedChannel;
import cpusim.iochannel.ConsoleChannel;
import cpusim.util.CPUSimConstants;
import java.io.File;
public class Menu extends ConsoleChannel {
    private final StringBuilder line = new StringBuilder();
    private String prompt = "";
    public Menu() { super("[Console]"); }
    protected void emit(String s) { super.writeString(s); }
    protected String input(String s) { return super.readString(s); }
    public void writeString(String s) {
        String prefix = "Output: ";
        if (!s.startsWith(prefix)) { emit(s); return; }
        String data = s.substring(prefix.length()).replace("\r","").replace("\n","");
        if (data.length()!=1) {
            emit("Result  =  " + data.trim() + "\n");
            return;
        }
        char ch=data.charAt(0);
        if(ch=='|') { emit(line.toString()+"\n"); line.setLength(0); }
        else if(ch=='~') { prompt=line.toString(); line.setLength(0); }
        else line.append(ch);
    }
    public String readString(String ignored) {
        String p=prompt.isEmpty()? "Input > " : prompt+" > ";
        prompt="";
        while(true) {
            String v=input(p).trim();
            try { Short.parseShort(v); return v; }
            catch(NumberFormatException e) { emit("Enter one integer from -32768 to 32767.\n"); }
        }
    }
    public static void main(String[] args) throws Exception {
        File dir=new File(Menu.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile();
        ((BufferedChannel)CPUSimConstants.CONSOLE_CHANNEL).setState(new Menu());
        cpusim.Main.main(new String[]{"-m",new File(dir,"Studio.cpu").getAbsolutePath(),
                                      "-t",new File(dir,"Menu.a").getAbsolutePath()});
    }
}
