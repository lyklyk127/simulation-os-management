import java.awt.*;

public class Clock_thread extends Thread{
    public static int COUNTTIME=0;
    public static void TIME_COUNT(){  //对COUNTTIME进行计时操作

        COUNTTIME=COUNTTIME+1;
    }
    public static int speed;  //CPU运行速度，可调节
    public static boolean Sign=false;  //控制时钟运行状态的标志

    public static void GO() {  //通过控制符控制时钟开启或结束
        Sign=true;
    } //启动时钟
    public static void STOP() {
        Sign=!Sign;
    } //停止时钟
    public static int GetTime(){  //显示仿真时钟的时间
        return COUNTTIME;
    }

    public static void PrintTime() {  //打印仿真时钟的时间

        System.out.print(GetTime()+" ");
    }
    public void run() {

        while(true) if(Clock_thread.Sign){
            {
                Visible.Lock.lock();                       //请求锁
                try {

                    Visible.Condition.signalAll();   //唤醒等待队列的进程
                }
                finally {
                }
                try {
                    speed=Integer.parseInt(Visible.textField_4.getText());
                    System.out.println(Clock_thread.GetTime()+"---------------------------------------------------------");  //输出时间
                    Visible.textField_1.setText(String.valueOf(Clock_thread.GetTime()));  //输出GUI时间

                    System.out.println("BuffState "+Memory.Buffer);
                    Memory.printstate();
                    MemoryGragh.update();
                    PCB.ShowQuene();  //GUI输出列表
                    if(PCB.number==IO.JobList.size())
                    {
                        PCB.number++;
                    }
                    Visible.scrollPane.getViewport().setViewPosition(new Point(0, Visible.scrollPane.getVerticalScrollBar().getMaximum()));
                    Thread.sleep(speed);  //沉睡1秒
                    TIME_COUNT();  //CPU运行时间加一
                }
                catch(InterruptedException e) {
                    e.printStackTrace();
                }
                try {//正常的控制一秒运行一次
                    Visible.Condition.await();
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                Visible.Lock.unlock();//释放锁
            }
        }
    }
}


