package ConditionalStatements;

public class enumSample {
	
	enum Week{
		Mon, Tue, Wed, Thur, Fri, Sat;
	}
	
	public static void main(String[] args) {
		Week w = Week.Mon;
		switch(w)
		{
		case Mon: System.out.println("CBP Office");
		break;
		case Tue: System.out.println("Axle Offilce");
		break;
		case Wed: System.out.println("Axle Offilce");
		break;
		case Thur: System.out.println("WFH");
		break;
		case Fri: System.out.println("WFH");
		break;
		}
		
	}
}
