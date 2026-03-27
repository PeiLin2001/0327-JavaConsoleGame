package TheGame;

import java.util.Scanner;

public class GreenStage {

	public void start() {
		Scanner scan = new Scanner(System.in);
		plant plant = new plant();
		Chapter2 story = new Chapter2();
		
		int turn = 1;

		story.opening();
		story.greenGameText();
		
		while(plant.running == true)
		{
			
			System.out.println("\n===== 第 " + turn + " 週 =====");
			System.out.println("請選擇你的行動：");
			System.out.println("1. 澆水 💧　2. 施肥 🌾　3. 輕聲歌唱 🎵　4. 治療 🤍　5. 結束本回合");
			
			boolean turnEnd = false;
		
				while(turnEnd == false)
				{
					plant.showStatus();
					plant.waterNfer();
					
					int choice = scan.nextInt();
					
					switch(choice)
					{
					case 1:
						if(plant.isWatered() == false)
						{
							plant.water();
						}
						else
						{
							System.out.println("你已經為它補充過水分了。");
							System.out.println("過多的水，反而讓它有些不適……");
							plant.getsick();
						}
						System.out.println("你還想再為它做些什麼嗎？（1~5）");
						break;
						
					case 2:
						if(plant.isFertilized() == false)
						{
							plant.fertilize(scan);
						}
						else
						{
							System.out.println("土壤中的養分已經足夠了。");
							System.out.println("過量的施肥，可能會帶來負擔……");
							plant.getsick();
						}
						System.out.println("你還想再為它做些什麼嗎？（1~5）");
						break;
						
					case 3:
						System.out.println("「mi~~re~do~~re~mi~fami~re」"
								+ "植物:為甚麼要演奏春日影");
						System.out.println("你還想再為它做些什麼嗎？（1~5）");
						break;
						
					case 4:
						plant.cure();
						System.out.println("你還想再為它做些什麼嗎？（1~5）");
						break;
						
					case 5:
						turnEnd = true;
						break;
						
					default:
						System.out.println("這個行動沒有產生任何效果……");
					}
					
				}
				turn++;
				plant.grow();
		}
		
		story.greenEnd();
	}

}
