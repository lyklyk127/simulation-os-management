
public class MMU {
    static MMUu[] MMUList=new MMUu[20];
    static {
        for(int i=0;i<20;i++)
            MMUList[i]=new MMUu(-1,-1);
    }
    public static int visitMMU(int L_Address,int Memloc) //返回对应内存地址
    {
        int flag=-1;
        for(int i=0;i<3;i++)
        {
            System.out.println("visiting"+(Memloc));
            System.out.println("visiting"+(Memloc+i));
            if(MMUList[Memloc+i].visitadress()==L_Address)
                flag=Memloc+i;
        }
        return flag;
    }
    public static int update(int L_Address,int Memloc)  //缺页中断更新页面使用fifo
    {
        int i=0;
        int temp=MMUList[Memloc].visitintime();  //找出进入时间最早的
        for(int j=1;j<3;j++)
        {
            if(MMUList[Memloc+j].visitintime()<temp)
            {i=j;temp=MMUList[Memloc+j].visitintime();}
        }
        MMUList[Memloc+i].reset(L_Address,Clock_thread.GetTime());
        return Memloc+i;
    }
    public static void show(int Memloc)
    {
        for(int j=0;j<3;j++)
        {
            System.out.print(MMUList[Memloc+j].visitadress());
        }
        System.out.println();
    }

}

