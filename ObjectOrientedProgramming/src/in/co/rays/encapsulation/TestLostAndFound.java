package in.co.rays.encapsulation;

    public class TestLostAndFound {

	public static void main(String[] args) {

		LostAndFound laf = new LostAndFound();

		laf.setItemName("Pen");
		laf.setColor("Red");
		laf.setLostLocation("Coaching");

		System.out.println("Lost Item is = " + laf.getItemName());
		System.out.println("Item Color is = " + laf.getColor());
		System.out.println("Lost Location is = " + laf.getLostLocation());
		
		
		
		
		
		 
		
	}

}
