import java.util.Collections;
import java.util.LinkedList;

public class PCB implements Comparable<PCB>{
    private int ProID; //进程编号
    private int Priority; //进程优先数
    private int InTimes; //进程创建时间
    private int EndTimes; //进程结束时间
    private int PSW; //进程状态0：未知 1：运行：2：就绪 3：阻塞
    private int Runtimes; //进程运行时间列表
    private int TurnTimes; //进程周转时间统计
    private int InstrucNum; //进程包含的指令数目
    private int PC;  //程序计数器信息，记录下一条指令地址
    private int IR;  //指令计数器信息，记录当前执行的指令类型
    private int RqNum;  //就绪队列所处位置
    private int Rqtimes;  //就绪队列进入时间

    private int MemoryLoc=0;    //内存起地址
    private int L_Address;    //偏移地址
    private int MPageCOunt=0;
    private int[] supercount=new int[100];  //针对0、1指令独有的计时
    private static LinkedList<PCB> ReadyQuene= new LinkedList<PCB>(); //就绪队列


    private static LinkedList<PCB> ProcessList=new LinkedList<PCB>(); //存储所有PCB
    public static int number=0;  //记录完成的进程
    @Override
    public int compareTo(PCB arg0) {  //便于使用collection的sort函数
        // TODO Auto-generated method stub
        if(this.Priority>arg0.Priority)
            return 1;
        else if(this.Priority<arg0.Priority)
            return -1;
        else
            return 0;
    }
    public PCB(int ProID, int Priority, int InTimes, int InstrucNum, int memloc)
    {
        boolean iff=true;
        for(PCB e:ProcessList)
            if(ProID==e.getProID())
            {
                iff=false;
            }
        Priority=(int)(Math.random()*5+1);//给每个成为进程的作业用1到5的随机数赋优先级
        if(iff&&ProcessList.size()<=10) //限制最大进程数量为10
            CreateProcess(ProID,Priority,InTimes,InstrucNum,memloc);//创建进程
    }

    public void setMemoryLoc(int loc)
    {
        this.MemoryLoc=loc;
    }
    protected synchronized void CreateProcess(int ProID,int Priority,int InTimes,int InstrucNum,int Memloc)
    {
        //创建原语
        this.ProID=ProID;
         this.Priority=Priority;
        this.InTimes=Clock_thread.GetTime();
        this.InstrucNum=InstrucNum;
        this.Runtimes=0;
        this.TurnTimes=0;
        this.PSW=2;
        ProcessScheduling_thread.Times=0;
        this.Rqtimes=Clock_thread.GetTime();

        this.PC=0;
        this.IR=0;
        this.MemoryLoc=Memloc;
        ReadyQuene.offer(this);
        this.RqNum=ReadyQuene.indexOf(this);
        ProcessList.add(this);

        //GUI........

        System.out.println("ProcessCreate!! ProcessID "+ProID+"Priority "+Priority+"InTimes "+InTimes+"InstruNum "+InstrucNum+""
        );
        Visible.textArea.append(Clock_thread.GetTime()+":[创建进程:"+this.ProID+","+this.MemoryLoc+",连续空间动态分配]"+"\n");
        Visible.textArea_1.append("创建进程!! Process "+ ProID +" Priority "+ Priority +" InTimes "+ InTimes +" InstruNum "+ InstrucNum +"\n");

    }
    public synchronized void CancelProcess() {  //撤销进程的原语
        this.PSW=0;
        this.TurnTimes=Clock_thread.GetTime()-this.InTimes+1;
        Memory.FreeMemory(this.MemoryLoc);
        ProcessList.remove(this);
        ReadyQuene.remove(this);
        Process.GetProcessRoom().remove(pcbTOprocess(this));
        number++;
        System.out.println("ProcessDONE!! ProcessID "+ProID+"TurnTime "+TurnTimes+"InstruNum "+InstrucNum);
        Visible.textArea.append(Clock_thread.GetTime()+":[终止进程"+ProID+"]"+"\n");
        Visible.textArea.append(Clock_thread.GetTime()+":[进程"+ProID+":"+InTimes+"+"+getInTimes()+"+"+TurnTimes+"]"+"\n");
        Visible.textArea_1.append("终止作业!! ProcessID "+ ProID +"Turntime "+ TurnTimes +"InstruNum "+ InstrucNum +"\n");
    }

    public static void SortRqQuene() {   //优先级排列
        Collections.sort(ReadyQuene);
    }
    public int getProID ()
    {
        return this.ProID;
    }

    public int getInTimes ()
    {
        return this.InTimes;
    }
    public int getEndTimes () {return this.EndTimes;}
    public int getPSW ()
    {
        return this.PSW;
    }

    public int getPC ()
    {
        return this.PC;
    }
    public int getIR ()
    {
        return this.IR;
    }


    public int getMemoryLoc()
    {
        return this.MemoryLoc;
    }


    public void setPSW (int PSW)
    {
        this.PSW=PSW;
    }

    public void setIR (int IR)
    {
        this.IR=IR;
    }


    public void setRqtimes (int Rqtimes)
    {
        this.Rqtimes=Rqtimes;
    }

    public void setL_Add(int e)
    {
        this.L_Address=e;
    }


    public int getaddress()
    {
        return this.L_Address;
    }//在CPU类中被调用，获得内存物理块中的物理地址
    public static PCB pollRQ() {       //用于进程进入运行，然后更新序号
        // TODO Auto-generated method stub
        PCB i=ReadyQuene.poll();
        for(PCB e:ReadyQuene)
            e.RqNum=ReadyQuene.indexOf(e);
        return i;
    }

    public static  Process pcbTOprocess(PCB pcb)  //用于process到pcb的转换
    {
        if(pcb==null)
            return null;
        for(Process e : Process.GetProcessRoom())
        {
            if(pcb.getProID()==e.getProID())
                return e;
        }
        return null;
    }
    public boolean iftimesliceleft()    //检查是否时间片还有剩余
    {
        if(ProcessScheduling_thread.Times!=0)
            return true;
        else
            return false;
    }
    public static void joinRqQuene(Process loadingprocess) {  //加入就绪队列，然后更新进入时间
        // TODO Auto-generated method stub
        ReadyQuene.offer(loadingprocess);
        loadingprocess.setRqtimes(Clock_thread.GetTime());
        SortRqQuene();
    }
    public void Running() {  //初步运行指令
        Instructions temp=pcbTOprocess(this).GetIns().get(this.getPC());
        this.setIR(temp.getins());
        //this.setL_Add(temp.getAddress());
        this.Runtimes=this.Runtimes+1;
        ProcessScheduling_thread.Times=ProcessScheduling_thread.Times-1;         //时间片减 1
    }
    public void RunningIR0(int b) {
        //对于指令为0运行后pc加一，然后判断是否已完成

        if(this.PC< this.InstrucNum-1)
        {this.supercount[PC]=this.supercount[PC]+1;     //this ins 检查第几次运行 保证运行时间正确 仅有0、1指令需要
            if(this.supercount[PC]==b)
                this.PC=this.PC+1; //next ins
            CPU.SetCPUState(true);
        }
        else {
            this.CancelProcess();
            CPU.SetCPUState(false);
        }
    }
    public  void pageplus() {

        this.MPageCOunt=this.MPageCOunt+1;
    }

    public static void ShowQuene() {   //输出队列中的进程
        String temp=new String();
        for(PCB e:ReadyQuene)
        {

            temp=":"+e.getProID()+":"+(e.InstrucNum- e.PC);
            Visible.textArea.append(Clock_thread.GetTime()+":[进入就绪队列"+temp+"]"+"\n");
            while(ProcessScheduling_thread.Times==0){
                ProcessScheduling_thread.ResetTimeSlice();
                SortRqQuene();
                Visible.textArea.append(Clock_thread.GetTime()+":[重新进入就绪队列"+temp+"]\n");
            }

        }
        System.out.println("ready"+temp);

    }

}

