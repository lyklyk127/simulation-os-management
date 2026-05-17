public class JobScheduling_thread extends Thread{
    public void run() {
        while(true) if(Clock_thread.Sign){
            {
                Visible.Lock.lock();
                try {
                    Visible.Condition.signalAll();
                }
                finally {
                }
                if(JCB.Ifempty()==false)  //作业等待队列不为空执行
                    DO();
                try {
                    Visible.Condition.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Visible.Lock.unlock();}
        }
    }
    public static void DO() {
        if((JCB.Ifempty()==false)&&(Memory.free1memory()>=3))//检查作业控制块队列是否为空并且内存的可使用空间是否有至少3个单位
        {
            int loc=Memory.GetMemory();//查看是否在内存中有空闲内存，如果满足条件，则获取一个空闲的内存位置（Memory.GetMemory()）
            JCB jcb=JCB.poll();  //从作业控制块队列中获取一个作业控制块（JCB.poll()）
            jcb.JobToProcess(loc);//将该作业控制块分配给内存位置（jcb.JobToProcess(loc)）
        }
    }

}

