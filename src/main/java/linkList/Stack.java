package linkList;

public interface Stack {
    //把英雄推入到最后位置
    public void push(Hero h) throws InterruptedException;
    //把最后一个英雄取出来
    public Hero pull() throws InterruptedException;
    //查看最后一个英雄
    public Hero peek();
}
