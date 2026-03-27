package TheGame;

import java.util.Scanner;

public class BlueStage {
	Scanner scan = new Scanner(System.in);
	Chapter1 story = new Chapter1();
	
	private static char[][] Maze = {
			{'#', '#', '#', '#', '#'},
		    {'#', 'P', '!', 'E', '#'},
		    {'#', ' ', '#', ' ', '#'},
		    {'#', '!', ' ', '!', '#'},
		    {'#', '#', '#', '#', '#'}
		    
			};

	int endX = 1;
	int endY = 3;
	
	int playerX = 1;
	int playerY = 1;
	
//	判斷方向
	public String getDirection(int px, int py, int ex, int ey) {
	    if (px > ex) return "上 (W)";
	    if (px < ex) return "下 (S)";
	    if (py > ey) return "左 (A)";
	    if (py < ey) return "右 (D)";
	    return "已到達";
	}
	
	public void start() {
		story.opening();
		story.blueGameText();
		while(true)
		{
			System.out.println("===========================================");
            System.out.print("輸入W(上)/S(下)/A(左)/D(右)移動：");
            System.out.println("起點座標: 第" + playerX + "橫排, 第" + playerY + "直排");
            char choose = scan.next().toUpperCase().charAt(0);
//            System.out.println("DEBUG輸入: [" + choose + "]");
            //charAt(index) : 傳回指定索引處的字元。
            
			int newX = playerX;
			int newY = playerY;
			
			switch(choose)
			{
				case 'W': newX--; break;
		    		case 'S': newX++; break;
		    		case 'A': newY--; break;
		    		case 'D': newY++; break;
				default:System.out.println("發生不明錯誤");continue;
			}
			
			//撞牆
			if (Maze[newX][newY]== '#')
	        {
				System.out.println("你撞上了一道無形的阻礙。");
				System.out.println("前方似乎不是正確的方向……");
	            continue;
	        }
			
			// 事件 !
            if (Maze[newX][newY] == '!') {
            		String direction = getDirection(newX, newY, endX, endY);
            		System.out.println("你感覺到空氣產生了一絲波動……");
            		System.out.println("那股引力，似乎在指引你：往 " + direction + " 前進。");
            }

            // 終點 E
            if (Maze[newX][newY] == 'E') {
            		System.out.println("那道熟悉的引力，在此刻變得無比強烈——");
            		System.out.println("你終於抵達了它的源頭。");
            		System.out.println();
            		scan.nextLine();
            		scan.nextLine();
            		story.blueEnd();
                break;
            }
            
            //移動玩家
            if (Maze[newX][newY] != '#') {
            	
//            清掉舊座標的位置
            Maze[playerX][playerY] = ' ';
            
//            更新座標
            playerX = newX;
            playerY = newY;
            
//            放上新的位置
            Maze[playerX][playerY] = 'P';
            System.out.println("（目前位置：第" + playerX + "橫排，第" + playerY + "直排）");
			
            }
			
		}
		
		

		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
}
