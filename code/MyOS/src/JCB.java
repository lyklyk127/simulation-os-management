import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class JCB implements Comparable<JCB> {
    private int JobID;
    private int InsNum;
    private int Priority;
    private int InTime;
    private int TurnTime;  //运转时间

    private int MemoryLoc;    //内存中起地址
    private static LinkedList<JCB> QueueList = new LinkedList<JCB>();  //job等待队列
    private static LinkedList<JCB> JCBList = new LinkedList<JCB>();  //所有的job

    public JCB(int jobid, int intime, int insnum) {
        this.JobID = jobid;
        this.InTime = intime;
        this.InsNum = insnum;
        this.CreateJob();  //直接创建job
        System.out.println("CreateNewJob");
    }

    public void CreateJob()   //Create
    {
        //默认为16块物理块（除4块缓冲区外）
        QueueList.offer(this);
        JCBList.offer(this);
        Collections.sort(QueueList);  //需要根据优先级排序
    }

    public void JobToProcess(int loc)  //JCB to Process
    {
        this.MemoryLoc = loc;
        ArrayList<Instructions> InsSegments;
        if (this.JobID > 6) {
            InsSegments = new ArrayList<Instructions>();
            for (int i = 1; i <= InsNum; i++) {
                Instructions a = new Instructions(i, (int) (Math.random() * 2),(int) (Math.random() * 3) + 1,1);
                InsSegments.add(a);
            }
        } else {

            String filename = "./input1/" + this.JobID + ".txt";//导入input1中的作业文件如1.txt

            InsSegments = IO.LoadInsFile(filename);
        }
        Process a = new Process(this.JobID, this.Priority, this.InTime, this.InsNum, InsSegments, this.MemoryLoc);


        //载入Mloc
    }

    public void CancelJob() {  //撤销
        this.TurnTime = Clock_thread.GetTime() - this.InTime + 1;
        JCBList.remove(this);
    }

    @Override
    public int compareTo(JCB arg0) {  //便于使用collection的sort函数
        // TODO Auto-generated method stub
        if (this.Priority > arg0.Priority)
            return 1;
        else if (this.Priority < arg0.Priority)
            return -1;
        else
            return 0;
    }

    public static boolean Ifempty()  //return first  Queuelist
    {
        JCB jcb = QueueList.peek();
        if (jcb == null)
            return true;
        else
            return false;
    }

    public static JCB poll() {   //
        return QueueList.poll();
    }

}
