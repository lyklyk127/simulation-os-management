import java.util.ArrayList;

public class Process extends PCB{
    private ArrayList<Instructions> insSegments;
    private static ArrayList<Process> ProcessRoom=new  ArrayList<Process>();

    public static ArrayList<Process> GetProcessRoom(){  //返回所有的进程列表
        return Process.ProcessRoom;
    }

    public ArrayList<Instructions> GetIns(){           //返回代码段
        return insSegments;
    }
    public Process(int ProID, int Priority, int InTimes, int InstrucNum, ArrayList<Instructions> Segments, int Memloc) {
        super(ProID, Priority, InTimes, InstrucNum,Memloc);
        this.insSegments=Segments;
        ProcessRoom.add(this);
    }
}

