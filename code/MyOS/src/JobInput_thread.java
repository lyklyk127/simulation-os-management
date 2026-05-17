import java.util.ArrayList;

public class JobInput_thread extends Thread{   //需要进程进程保护，每十秒检查一次
    public void run() {
        while(true) if(Clock_thread.Sign){
            Visible.Lock.lock();                       //请求上锁
            try {
                Visible.Condition.signalAll();   //唤醒等待队列的进程
            }
            finally {
            }
            if(Clock_thread.GetTime()%10==0)
                CheckJob(IO.JobList);
            try {//正常的控制一秒运行一次
                Visible.Condition.await();
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            Visible.Lock.unlock();//释放锁
        }

    }

    public  static void CheckJob(ArrayList<Job> jCList) {  //检查作业产生的代码段
        int currenttime=Clock_thread.GetTime();        //每十秒查看一次CPU是否有新作业请求，如果有就创建这个作业
        for(Job i:jCList) {
            if(i.gettime()<=currenttime&&i.gettime()>currenttime-10) {
                new JCB(i.getid(),i.gettime(),i.getinsnum());
                Visible.textArea.append(Clock_thread.GetTime()+":[新增作业: "+i.getid()+"，"+i.gettime()+"，"+i.getinsnum()+"]"+"\n");

            }
        }
    }

}



