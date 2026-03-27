package TheGame;

import java.util.Random;
import java.util.Scanner;

public class PlayerRed {
	Scanner scan = new Scanner(System.in);
	Random rand = new Random();
	elf elf;
	
	int energy = 100;
	
//	建構精靈
	public PlayerRed(TheGame.elf elf) {
		this.elf = elf;
	}

//	玩家行動
	public void action()
	{
		showMenu();
		int choose = scan.nextInt();
		
		switch(choose)
		{
		case(1):
			sendEnergy();
			break;
			
		case(2):
			soothe();
			break;
			
		case(3):
			magic(); //使用道具
			break;
			
		case(4):
			elf.setTrust(100);
			break;
			
		default:
			System.out.println("oof");
		
		}
	}
	
//	遊戲選單(提示使用者)
	public void showMenu() {
		System.out.println("1. 傳遞能量 2.安撫精靈 3.使用道具");
	}
	
	
//	主角行動細節
	public void sendEnergy() {
		elf.setTrust(10);
		energy -= 10;
		System.out.println("你將溫柔的能量輕輕地贈與給她。她微弱的光芒，稍微穩定了下來。");
		System.out.println("精靈對你的信任感+10");
		System.out.println("你的能量-10");
	}
	
	
	public void soothe(){
		elf.setTrust(10);
		System.out.println("想要對精靈說什麼呢?(按下空白鍵或換行結束)");
		String input = scan.next();
		System.out.println("「" + input + "」");
		System.out.println("你輕聲安撫精靈...");
		System.out.println("她身上的光芒輕輕顫動一下。");
		System.out.println();
		System.out.println("精靈對你的信任感+10");
	}
	
	public void magic() {
		System.out.println("你發現遠處出現某樣東西，這個東西有如魔法般奇妙，\r\n"
				+ "也許這個世界還殘留著一點奇蹟。");
		System.out.println("===========================================");
		int tool = rand.nextInt(3);
		switch (tool)
		{
		case(1):
			MagicToCreateAFieldOfFlowers();//變出花田的魔法
			break;
			
		case(2):
			MagicConchShell();
			break;
		
		case(3):
			MagicGuitar();
			break;
			
		default:
			MagicGuitar();
			break;
		}
	}
	
//	神秘道具
//	01 變出花田的魔法
	public void MagicToCreateAFieldOfFlowers()
	{
		System.out.println("一聲輕響。\r\n"
				+ "\r\n"
				+ "原本荒蕪的地面，悄悄綻放出一整片花。\r\n"
				+ "\r\n"
				+ "雖然失去了紅色——\r\n"
				+ "但依然美得讓人移不開視線。\r\n"
				+ "\r\n"
				+ "她靜靜地欣賞了，很久，很久");
		System.out.println("精靈對你的信任感+20");
		elf.setTrust(20);
		energy -= 20;
	}
	
//	02 神奇海螺
	public void MagicConchShell()
	{
		System.out.println("「你看，這是神奇海螺喔!你可以問他好多問題...」");
		System.out.println("「.....」");
		System.out.println("她看了你一眼。\r\n"
				+ "……好像有點無奈。");
		System.out.println("信任感稍微增加了5點");
		System.out.println();
		elf.setTrust(5);
	}
	
// 03 魔法吉他
	public void MagicGuitar()
	{
		System.out.println("♪✷｡♫ ˚⊕♭ ﾟ.");
		System.out.println("出現了一把反映內心的魔法吉他");
		System.out.println("柔和的音符擴散在空氣中");
		System.out.println("你沒有說話。\r\n"
				+ "但你替著想的內心已經被聽見了。");
		System.out.println("「嘻嘻」");
		System.out.println("精靈輕輕笑了。\r\n"
				+ "那是你第一次，看見她的光變得溫暖。");
		System.out.println("信任感增加30點");
		elf.setTrust(30);
		energy -= 30;
	}
	
	

}
