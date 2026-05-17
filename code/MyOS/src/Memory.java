import java.util.Collections;
import java.util.LinkedList;

public class Memory {
    public static boolean[] Memory=new boolean[20]; //指20个内存物理块，16个用户区以及4个缓冲区
    public static boolean Buffer=false;  //缓存区 default=false
    public static LinkedList<MemoryDataS> MemoryList=new LinkedList<MemoryDataS>();//将20个内存物理块抽象成数列


    static{ //初始化内存
        for(int i=0;i<20;i++)
            Memory[i]=false;
        MemoryDataS FreeArea1= new MemoryDataS(16,4,false);  //4-19为可用内存
        MemoryList.offer(FreeArea1);
    }
    public static void printstate()
    {
        if(!Buffer)
        {System.out.println("缓冲区无进程");
            Visible.textArea.append(Clock_thread.GetTime()+":[缓冲区无进程"+"]\n");
            Visible.textField_11.setText("无进程");
        }
        else
        {
            Visible.textField_11.setText("占用中");
        }
    }

    public static boolean getBuffState()  //BUFF!
    {
        return Buffer;
    }

    public static void Sort()  //对新增的内存区域进行排序
    {
        Collections.sort(MemoryList);

    }
    public static  void CombineFreeMemory() {  //合并空闲内存
        for(int i=0;i<MemoryList.size();i++)
        {   int number=0;
            if(MemoryList.get(i).getOccupySta()==false)
            {
                number++;
                for(int j=i+1;j<MemoryList.size();j++)
                {
                    if(MemoryList.get(j).getOccupySta()==false)
                        number++;
                    else
                        break;
                }
                if(number>1)
                {
                    MemoryDataS first=MemoryList.get(i);
                    MemoryDataS last=MemoryList.get(i+number-1);
                    int size=last.getStartLoc()-first.getStartLoc()+last.getDSize();
                    first.Update(size, false);
                    for(int k=1;k<=number-1;k++)
                        MemoryList.remove(i+1);
                }
            }
        }
    }


    public static int search(int StartLoc) //寻找特定开始的内存
    {
        for(MemoryDataS e:MemoryList)
        {
            if (e.getStartLoc()==StartLoc)
            {return MemoryList.indexOf(e);}
        }
        return -1;
    }

    public static int GetMemory()  //存入内存
    {
        int NeedSize=3;

        boolean flag=false;
        int number=-1;
        for(MemoryDataS e:MemoryList)
        {
            if(e.getOccupySta() == false && e.getDSize()>=NeedSize)
            {flag=true;number=MemoryList.indexOf(e);
                break;}
        }
        if(flag==true)
        {

            MemoryDataS old_one=MemoryList.get(number);
            int size=old_one.getDSize()-NeedSize;
            if(size==0)
            {
                old_one.Update(NeedSize, true);
                Sort();
                int first=old_one.getStartLoc();
                for(int j=0;j<3;j++)
                {
                    Memory[first+j]=true;
                }
                return old_one.getStartLoc();
            }
            else
            {
                old_one.Update(NeedSize, true);
                int Startloc=old_one.getStartLoc()+NeedSize;
                MemoryDataS new_one=new MemoryDataS(size,Startloc,false);
                int first=old_one.getStartLoc();
                for(int j=0;j<3;j++)
                {
                    Memory[first+j]=true;
                }
                MemoryList.offer(new_one);
                Sort();
                return old_one.getStartLoc();
            }
        }
        else
        {
            System.out.println("NO FREE MEMORY");
            return -1;
        }


    }
    public static void FreeMemory(int StartLoc)  //释放内存
    {
        int id=search(StartLoc);
        if(id!=-1)
        {
            MemoryList.get(id).Free();
            int first=MemoryList.get(id).getStartLoc();
            for(int j=0;j<3;j++)
            {
                Memory[first+j]=false;
            }
            Sort();
            CombineFreeMemory();
        }
        else
            System.out.println("Free Memory Error");
    }
    public static boolean visit(int loc)
    {
        if(Memory[loc]==true)
            return true;
        else
            return false;
    }
    public static int free1memory() {
        int count=0;
        for(int i=4;i<20;i++)
            if(Memory[i]==false)
                count++;
        return count;
    }


}
