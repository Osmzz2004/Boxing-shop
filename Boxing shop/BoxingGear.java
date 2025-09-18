public class BoxingGear extends BoxingEquipment
{
    private String size;
    private String material;

    public BoxingGear()
    {
        super();
        this.size = "";
        this.material = "";
    }

    public BoxingGear(double price,String colour,String product,int stock,String size,String material)
    {
        super(price,colour,product,stock);
        this.size = size;
        this.material = material;
    }
    
    public String getSize()
    {
        return this.size;
    }
    
    public String getMaterial()
    {
        return this.material;
    }
    
    public void setSize(String size)
    {
        this.size = size;
    }
    
    public void setMaterial(String material)
    {
        this.material = material;
    }
    
    public String toString()
    {
        return super.toString() + "\n" +
        "Size : " + this.size + "\n" + 
        "Material : " + this.material;
    }
}
