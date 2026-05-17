public class Job {
    private int JobsID; //作业序号
    private int InstrucNum; //作业包含的指令条目
    private int InTimes;  //作业请求的时间

    public Job(int jobsid, int intime, int instrucnum) {   //构造方法，初始化作业的对象
        this.JobsID = jobsid;
        this.InstrucNum = instrucnum;
        this.InTimes = intime;
    }

    public int getid() {
        return this.JobsID;
    }   //获得作业序号

    public int gettime() {
        return this.InTimes;
    }  //获得作业请求的时间

    public int getinsnum() {
        return this.InstrucNum;
    }  //获得作业包含指令的条目

}
