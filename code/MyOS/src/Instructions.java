//指令类。
public class Instructions {
    private int Instruc_ID;
    private int Instruc_State;   //指令类作为一个结构体，用到的只有指令种类，只需要返回指令种类
     private int L_Address;   //逻辑地址
    private int InRunTimes;   //指令运行时间
    public Instructions(int id, int state, int address, int time) {
        this.Instruc_ID=id;
        this.Instruc_State=state;
          this.L_Address=address;
        this.InRunTimes=time;
    }
    public int getins() {
        return this.Instruc_State;
    }
        public int getaddress()
    {
        return this.L_Address=(int)(Math.random()*20);
    }
    public int getInRunTimes()
    {
        return this.InRunTimes;
    }
}

