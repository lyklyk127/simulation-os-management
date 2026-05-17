public class ProcessScheduling_thread extends Thread {
    public static int Times; //当前进程在cpu运行的剩余时间片秒数
    public static void ResetTimeSlice() {   //resettime
        Times = 3;        //重置时间片为3
    }
    public void run() {
        while(true) if(Clock_thread.Sign){
            {
                Visible.Lock.lock();
                try {
                    Visible.Condition.signalAll();  // 唤醒所有等待在 Visible.Condition 上的线程
                }
                finally {
                }
                ProcessScheduling(); //执行调度的过程
                try {
                    Visible.Condition.await(); // 线程等待，释放锁，直到被其他线程唤醒
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Visible.Lock.unlock();} //释放锁
        }
    }
    public static void SetSchedulingTime() { //当运行进程的时间片用完时调用时间片重置函数
        ResetTimeSlice();
    }
    public  static void ProcessScheduling() { //进程调度，使用LZ时间片轮转算法
        // TODO Auto-generated method stub
        PCB.SortRqQuene();   //首先对于就绪队列进行排序，确定正确的队头元素
        if(CPU.GetCPUState()== true )     //根据CPU的运行状态选择是否拿出新元素还是就当前进程继续执行
        {
            if(CPU.loadingprocess.iftimesliceleft()) //如果当前进程的时间片还有剩余，就选择继续执行
                CPU.DOINSTRUC();
            else {
                CPU.loadingprocess.setPSW(2);    //如果当前进程的时间片已经用完，那么就设置为就绪态然后加载新进程
                PCB.joinRqQuene(CPU.loadingprocess);
                CPULoadProcess(PCB.pcbTOprocess(PCB.pollRQ()));
                SetSchedulingTime();//重置新的时间片
                CPU.DOINSTRUC();
            }
        }
        else
        {
            PCB firstPcb=PCB.pollRQ();         //如果CPU不再执行，那么根据就绪队列是否有进程来选择执行或者不执行
            if(firstPcb==null)
            {
                //GUI
                System.out.println("CPU FREE");
                Visible.textArea.append(Clock_thread.GetTime()+":[CPU空闲]\n");
                Visible.textField_2.setText("空闲");
            }
            else
            {
                System.out.println("xxxxxxxx"+firstPcb.getProID());
                CPULoadProcess(PCB.pcbTOprocess(firstPcb));
                CPU.SetCPUState(true);
                SetSchedulingTime();
                CPU.DOINSTRUC();

            }
        }
    }
    public static void CPULoadProcess(Process process) //CPU用于装载进程，需要切换CPU状态
    {
        CPU.TurnToCore(true);
        process.setPSW(1);
        CPU.loadingprocess=process;
        CPU.TurnToUser(true);
        CPU.SetIR(process.getIR());
        CPU.SetPC(process.getPC());
        CPU.SetPSW(process.getPSW());
    }
}
