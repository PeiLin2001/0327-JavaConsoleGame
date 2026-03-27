package TheGame;

import java.util.Scanner;

public class Redstage {

	public void start()
	{
		Scanner scan = new Scanner(System.in);
		elf elf = new elf();
		Chapter3 story = new Chapter3();
		PlayerRed player = new PlayerRed(elf);
		
		story.opening();
		story.redGameText();
		
		while(true)
		{
			System.out.println("\n--- 狀態 ---");
            System.out.println("你的能量: " + player.energy);
            System.out.println("精靈的信任: " + elf.getTrust());
            System.out.println("精靈的不安: " + elf.getHostility());
            System.out.println("\n你要怎麼做？");
            
            player.action();
            elf.react();
            
            // 判斷結果
            if (elf.getTrust() >= 100) {
                System.out.println("\n✨ 恭喜過關");
                System.out.println();
                System.out.println();
                System.out.println();
                story.redEnd();
                break;
            }

            if (elf.getHostility() >= 100 || player.energy <= 0) {
            		System.out.println("\n💔 精靈的情緒失控了。");
            		System.out.println("那份連結，最終還是沒能建立……");
            		System.out.println("也許，你還沒準備好理解它。");
            		System.out.println("又或者，你們只是還沒相遇在對的時刻。");
                break;
            }
            
		}
		
		
		 scan.close();
		 
		 
		 
	}
}
