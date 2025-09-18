

public class PunchingBags extends BoxingEquipment
{
    private int bagHeight;
    private int bagWeight;

    public PunchingBags()
    {
        super();
        this.bagHeight = 0;
        this.bagWeight = 0;
    }

    public PunchingBags(double price,String colour,String product,int stock,int bagHeight,int bagWeight)
    {
         super(price,colour,product,stock);
        this.bagHeight = bagHeight;
        this.bagWeight = bagWeight;
    }
    
     public int getBagHeight()
    {
        return this.bagHeight;
    }
    
     public int getBagWeight()
    {
        return this.bagWeight;
    }
    
      public void setBagHeight(int bagHeight)
    {
        this.bagHeight = bagHeight;
    }
    
      public void setBagWeight(int bagWeight)
    {
        this.bagWeight = bagWeight;
    }
    
    public String toString()
    {
        String sentence;
        sentence = super.toString() + "\n" +
        "Height : " + this.bagHeight + "cm" + "\n" +
        "Weight : " + this.bagWeight + "kg";
        
        if (sentence == null)
        {
            System.out.println("\nNo products on sale");
        }
        else
        {
            System.out.println(sentence);
        }
        return sentence;
    }
}
