package TheGame;

import java.util.Scanner;

public class plant {
	Scanner scan = new Scanner(System.in);
	
	
	public int growth = 0; // 0=種子, 1=發芽, 5=茁壯, 7=開花, 8=死亡
	private boolean sick = false;
	private boolean isWatered = false;
	private boolean isFertilized = false;
	private boolean isBlossoming = false;
	public boolean running = true;
	
//	澆水
	public void water()
	{
		this.isWatered = true;
		System.out.println("你小心地為它澆水，土壤變得濕潤而柔軟。");
	}
	
//	施肥
	public void fertilize(Scanner scan)
	{
		System.out.println("你思考著，要為它補充哪一種養分：");
		System.out.println("1. 氮肥（促進葉片與生長）");
		System.out.println("2. 磷肥（幫助扎根與開花）");
		System.out.println("3. 鉀肥（強化整體狀態）");
		int choiceFer = scan.nextInt();
		
		switch(choiceFer)
		{
			case(1):
				System.out.println("你為它補充了氮肥，葉片似乎更有活力了。");
			break;
			
			case(2):
				System.out.println("你為它補充了磷肥。");
				this.isBlossoming = true;
				System.out.println("它的內部，似乎正悄悄產生變化……");
			break;
			
			case(3):
				System.out.println("你為它補充了鉀肥，整體看起來更加穩定。");
			break;
			
			default:
				System.out.println("春日影");
		}
		this.isFertilized = true;
	}
	
	
//	植物生長主程式
	public void grow() {
		if (sick) {
			System.out.println("葉片出現異樣，它似乎生病了……");
			System.out.println("也許需要你的照顧。");
            return;
        }
		
		if (isWatered)
		{
			if(isFertilized)
			{
				this.growth += 2;
				getsick();
			}
			else
			{
				this.growth ++;
			}
		}
		else
		{
			System.out.println("土壤逐漸乾裂，它似乎失去了成長的力量……");
			System.out.println("(植物沒有成長)");
			getsick();
		}
		
		showStatus();
		
		//成功條件		
		if (this.growth >= 5) {
		    if (!this.isBlossoming) {
		        System.out.println("它已經成長茁壯，但似乎還缺少開花的契機……");
		    }
		    else if (this.sick) {
		        System.out.println("它看起來已經準備綻放，但病狀阻礙了它……");
		    }
		    else {
		    		System.out.println("恭喜你完成本階段的任務");
		        System.out.println("那株植物，在你眼前緩緩綻放。");
		        scan.nextLine();
		        this.running = false;
		    }
		}
		
		//rest
		isWatered = false;
		isFertilized = false;
	}
	
//	病蟲害
	public void getsick()
	{
		int diseaseProbability = (int)(Math.random() * 5) + 1;
		if(diseaseProbability == 5)
		{
			this.sick = true;
			System.out.println("植物生病了!請進行治療");
		}
	}
	
    public void cure() {
        if (sick) {
            sick = false;
            System.out.println("你細心地照料它，狀態逐漸穩定下來。");
        } else {
        		System.out.println("它看起來很健康，靜靜地生長著。");
        }
    }
    
//    當前狀態
    public void showStatus() {
        System.out.println("\n🌱 當前狀態：" + getStage());
        if (sick) System.out.println("狀態：生病 🤒");
    }
    
    private String getStage() {
        if (growth == 0) return "種子";
        if (growth == 1) return "發芽 🌱";
        if (growth <= 3) return "茁壯 🌿";
        if ((!isBlossoming) && growth >= 4) return "可以準備開花 🌼";
        if (isBlossoming && growth >= 5) return "花朵盛開 🌸";
        return "";
    }
    
    public void waterNfer() {
    	if (this.isWatered == true)
    	{
    		System.out.println("含水量 ■■■■■ 100%");
    	}
    	else
    	{
    		System.out.println("含水量 □□□□ 0%");
    	}
    	
    	if(this.isFertilized == true)
    	{
    		System.out.println("有施肥");
    	}
    	else
    	{
    		System.out.println("沒有施肥");
    	}

    }

    
//  確認膠水和施肥的狀態
	public boolean isWatered() {
		return isWatered;
	}

	public boolean isFertilized() {
		return isFertilized;
	}
	
	
	
    
    
    
    
    
    
    
    
    
    
    
    
}
	
	


