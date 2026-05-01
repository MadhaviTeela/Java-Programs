class Vehicle
{
        private String make;
        private String model;
        private int year;
        private String color;
        public Vehicle(String make,String model,int year,String color)
        {
                this.make = make;
                this.model = model;
                this.year = year;
                this.color = color;
        }
        public void setMake(String make)
        {
                this.make = make;
        }
        public void setModel(String model)
        {
                this.model = model;
        }
        public void setMake(int year)
        {
                this.year = year;
        }
        public void setColor(String color)
        {
               this.color = color;
        }
        public String getMake()
        {
                return make;
        }
        public String getModel()
        {
                return model;
        }
         public int getYear()
        {
                return year;
        }
        public String getInfo()
        {
                return "make-"+make+" model: "+model+" year: "+year+" color: "+getColor()                                                                                                                                                                                            ;
        }
        public String getColor()
        {
                return color;
        }
}
class Car extends Vehicle
{
        private int numDoors;
        public Car(String make,String model,int year,String color,int numDoors)
        {
                 super(make,model,year,color);
                 this.numDoors = numDoors;
        }
        public void numDoors(int numDoors)
        {
                this.numDoors = numDoors;
        }
        public int getnumDoors()
        {
                return numDoors;
        }
        
        public String getInfo()
        {
                return "make-"+getMake()+" model: "+getModel()+" year: "+getYear()+" color: "+getColor()+" numDoors: "+numDoors;
        }
}
class VehicleApp
{
        public static void main(String k[])
        {
                 Vehicle v = new Vehicle("Ford","Fusion",2021,"blue");
                 System.out.println(v.getInfo());
                Vehicle v1 = new Car("For","Fusio",2021,"yellow",4);
                 System.out.println(v1.getInfo());
        }
}