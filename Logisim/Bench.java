import com.cburch.logisim.circuit.*;
import com.cburch.logisim.data.*;
import com.cburch.logisim.file.*;
import com.cburch.logisim.instance.*;
import com.cburch.logisim.proj.Project;
import com.cburch.logisim.std.wiring.Pin;
import java.util.*;
import java.io.File;
class Bench {
 static CircuitState st;
 static Map<String,Instance> pins=new HashMap<>();
 static void drive(String n,int v){
 Instance i=pins.get(n); Pin.FACTORY.driveInputPin(st.getInstanceState(i),Value.createKnown(i.getAttributeValue(StdAttr.WIDTH),v));Pin.FACTORY.propagate(st.getInstanceState(i));st.getPropagator().propagate();}
 static long get(String n){return Pin.FACTORY.getValue(st.getInstanceState(pins.get(n))).toLongValue();}
 public static void main(String[] args)throws Exception{
 var f=new Loader(null).openLogisimFile(new File(args[0]),new HashMap<>());
 var p=new Project(f);
 try{
 var c=f.getMainCircuit();
 Analyze.getPinLabels(c).forEach((i,n)->pins.put(n,i));
 System.out.println(pins.keySet());
 st=CircuitState.createRootState(p,c,Thread.currentThread());st.getPropagator().propagate();
 if(args.length==1)for(var e:c.getNonWires()){
 String n=e.getFactory().getName();if(n.equals("Text")||n.equals("Tunnel"))continue;
 System.out.print(n+" "+e.getLocation()+" ");
 for(var a:e.getEnds())System.out.print(a.getLocation()+":"+a.getWidth()+" ");
 System.out.println();}
 else if(args[1].equals("view")){pulse("LOAD");pulse("SAVE");drive("OP",6);var img=new java.awt.image.BufferedImage(1160,690,1);var g=img.createGraphics();g.setColor(java.awt.Color.WHITE);g.fillRect(0,0,1160,690);g.setColor(java.awt.Color.BLACK);g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,java.awt.RenderingHints.VALUE_ANTIALIAS_ON);c.draw(new com.cburch.logisim.comp.ComponentDrawContext(new javax.swing.JPanel(),c,st,g,g.create()),Collections.emptySet());javax.imageio.ImageIO.write(img,"png",new File("view.png"));}else test();
 }finally{p.getSimulator().shutDown();}
 }
 static void check(long v,long exp,String context){if(v!=exp)throw new AssertionError(context+" got "+v+" expected "+exp);}
 static void pulse(String n){drive(n,1);drive(n,0);}
 static long at(int x,int y){return st.getValue(Location.create(x,y,true)).toLongValue();}
 static void test(){
 System.out.println("initial "+at(100,140)+" "+at(100,250));
 drive("LOAD",0);drive("SAVE",0);pulse("RESET");drive("OP",0);
 int count=0;
 for(int[] ab:new int[][]{{6,3},{10,20},{65535,1},{0,0},{0x7fff,1},{0xaaaa,0x5555},{0x1234,0x4321},{0x8000,0xffff}}){
 int a=ab[0],b=ab[1]; drive("A",a);drive("B",b);pulse("LOAD");
 int[] expected={a+b,a-b,a&b,a|b,a^b,~a,a*b,b};
 for(int i=0;i<8;i++){
 drive("OP",i);
 int y=expected[i]&65535;
 String context=String.format("%04X %04X op%d",a,b,i);
 check(get("LIVE"),y,context);
 check(get("Z"),y==0?1:0,"Z "+context);
 check(get("N"),y>>15,"N "+context);
 check(get("C"),i==0?(a+b)>>16:0,"C "+context);
 for(int j=0;j<4;j++)check(at(850+j*60,180),y>>(12-j*4)&15,"Digit "+j+" "+context);
 for(int j=0;j<3;j++)check(at(990,390+60*j),get(new String[]{"Z","N","C"}[j]),"LED "+j);
 pulse("SAVE");check(get("SAVED"),y,"save");drive("OP",(i+1)%8);check(get("SAVED"),y,"hold");
 System.out.printf("%s  %04X  %d%d%d  PASS%n",context,y,y==0?1:0,y>>15,i==0?(a+b)>>16:0);count++;
 }
 drive("A",12);drive("B",99);check(get("LIVE"),(a+b)&65535,"hold AB");
 pulse("RESET");check(get("SAVED"),0,"reset Y");check(get("LIVE"),0,"reset AB");
 }
 System.out.println(count+" combinations passed");
 }
}
