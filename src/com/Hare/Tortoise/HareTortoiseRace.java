package com.Hare.Tortoise;

public class HareTortoiseRace {

	public static void main(String[] args) {
		Thread Hare=new Thread(new RateRace("Hare",10,true));
		Thread Tortoise=new Thread(new RateRace("Tortoise",1,false));
        Hare.setPriority(Thread.MAX_PRIORITY);
        Tortoise.setPriority(Thread.MIN_PRIORITY);
        Hare.start();
        Tortoise.start();
	}

}
class RateRace implements Runnable{
	private final  String name;
	private final int speed;
	private final boolean isHare;
	public RateRace(String name,int speed,boolean isHare){
		this.name=name;
		this.speed=speed;
		this.isHare=isHare;
	}
	public void run() {
		for(int i=1;i<=100;i++) {
			try {
				System.out.println(name+ " ran"+i+"meters");
			
			   if(isHare && i==60) {
				   System.out.println(name+"is sleeping......");
				   Thread.sleep(1000);
			      }
			      Thread.sleep(100-speed);//faster=low sleep
			   }catch(InterruptedException e) {
					System.out.println(name+" was interrupted");
					return;//exit the loop if interrupted
				}
			//If participate finishes,stop the race
			if(i==100) {
				System.out.println(name+"  wins the race!");
				System.exit(0);
			}
		}
	}
}

