public class CPU {
    private static int IR; //对于CPU中的量存储为静态变量IR，存储当前指令的类型
    private static int PC; //对于CPU中的量存储为静态变量PC，存储当前指令的地址
    private static int PSW; //存储当前执行的进程的状态

    private static boolean CPUState = false;  //CPU状态默认为关闭
    private static boolean CPUCoreState = false;  //false代表CPU处于用户态，true为核心态
    private static boolean CPUInterrupt = false;   //关中断flag

    static Process loadingprocess = null;    //存储为CPU当时所加载的进程，该进程只处于CPU内
    static int[] ProtectCPU = new int[3];  //用于临时存储CPU的PC、IR、PSW

    static void SetInturrupt()  //切换关中断
    {
        CPUInterrupt = !CPUInterrupt;
    }

    public static int GetIR() {

        return CPU.IR;
    }

    public static int GetPSW() {

        return CPU.PSW;
    }

    public static boolean GetCPUState() {
        return CPU.CPUState;
    }

    public static void SetPC(int pc) {
        PC = pc;
    }

    public static void SetIR(int ir) {
        IR = ir;
    }

    public static void SetPSW(int psw) {
        PSW = psw;
    }

    public static void SetCPUState(boolean cpustate) {
        CPUState = cpustate;
    }

    public static void SetCPUCoreState(boolean cpucorestate) {
        CPUCoreState = cpucorestate;
    }

    public static void CPU_PRO() {    //CPU现场保护函数
        ProtectCPU[0] = IR;
        ProtectCPU[1] = PC;
        ProtectCPU[2] = PSW;
    }

    public static void CPU_REC() {     //CPU现场恢复函数
        IR = ProtectCPU[0];
        PC = ProtectCPU[1];
        PSW = ProtectCPU[2];
    }

    public static void TurnToCore(boolean b) {      //切换到核心态，将当前CPU内容保存
        // TODO Auto-generated method stub
        if (b) {
            CPU.SetCPUCoreState(true);
            CPU_PRO();
            Visible.textField_5.setText("核心态");
        }
    }

    public static void TurnToUser(boolean b) {      //切换到用户态，将内容还原到CPU
        // TODO Auto-generated method stub
        if (b) {
            CPU_REC();
            CPU.SetCPUCoreState(false);
            Visible.textField_5.setText("用户态");
        }
    }

    public static void DOINSTRUC() {
        // TODO Auto-generated method stub 进入CPU代表指令成功运行
        CPU.loadingprocess.Running();  //更新进程运行时间、时间片以及IR和PC
        CPU.SetIR(CPU.loadingprocess.getIR());   //装载CPU的IR
        int ActualLoc = MMU.visitMMU(CPU.loadingprocess.getaddress(), CPU.loadingprocess.getMemoryLoc()); //获得物理地址
        System.out.println("Loc=" + ActualLoc);
        if (ActualLoc < 0)  //若物理地址小于0发生缺页中断
        {
            CPU.loadingprocess.pageplus();
            CPU.TurnToCore(true); //将CPU切换到核心态
            System.out.println("NO PAGE!!");
            ActualLoc = MMU.update(CPU.loadingprocess.getaddress(), CPU.loadingprocess.getMemoryLoc());//更新物理地址
            System.out.println("MemoryLoc=" + ActualLoc);
            CPU.TurnToUser(true);

        }
        Memory.visit(ActualLoc);  //访问内存
        int flag = CPU.loadingprocess.GetIns().get(CPU.loadingprocess.getPC()).getInRunTimes();  //获得指令执行时间
        System.out.println("CPU is doing" + "ProcessID::" + CPU.loadingprocess.getProID() + "Insturctions::"
                + (CPU.loadingprocess.getPC() + 1) + "InstructionsType" + CPU.GetIR() + "InRunTime!" + flag);
        Visible.textArea.append(Clock_thread.GetTime() + "[运行进程:" + CPU.loadingprocess.getProID() + ":" + (CPU.loadingprocess.getPC() + 1)
                + "," + CPU.GetIR() + "," + (ActualLoc+10) + "," +ActualLoc +"]\n");
        Visible.textField_2.setText("用户态");
        Visible.textField_3.setText(CPU.loadingprocess.getPC() + 1 + "/" + CPU.GetIR());
        switch (CPU.IR)  //根据指令类型执行不同操作
        {
            case 0:
                CPU.loadingprocess.RunningIR0(flag);
                break;
            case 1:
                CPU.loadingprocess.RunningIR0(flag);
                break;

            default:
                break;
        }

    }




}