package TheGame;

import java.util.Random;

public class elf {
	Random rand = new Random();

		private int trust = 0; //信任感，達到100就成功
		private int hostility = 50; //敵意，太高不行
		
		public void react() {
			int act = rand.nextInt(10);
			if(act >= 3)
			{
				this.hostility -= 5;
				System.out.println();
				System.out.println("她沒有說話，但也沒有再閃躲。");
				System.out.println("敵意減少5");
			}
			else if (act == 2)
			{
				System.out.println("");
			}
			else
			{
				int dHostility = rand.nextInt(5);
				hostility += dHostility;
				System.out.println("她微微後退了一點，那道光變得有些不穩。");
				System.out.println("精靈仍舊對你有些防備");
				System.out.println("敵意增加" + dHostility);
			}
		}

		
		
//	getterNsetter
		public int getTrust() {
			return trust;
		}

		public int getHostility() {
			return hostility;
		}



		public void setTrust(int trust) {
			this.trust += trust;
		}

		public void setHostility(int hostility) {
			this.hostility += hostility;
		}
		
		
		


}
