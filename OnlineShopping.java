import java.util.*;
class Product
{
       private int productid;
       private String productname;
       private double price;
       public Product(int productid,String productname,double price)
       {
               this.productid = productid;
               this.productname = productname;
               this.price = price;
       }
       public void setProductid(int productid)
       {
              this.productid = productid;
       }
       public void setProductname(String productname)
       {
              this.productname = productname;
       }
       public void setProductprice(int price)
       {
              this.price = price;
       }
       public int getProductid()
       {
              return productid;
       }
       public String getProductname()
       {
              return productname;
       }
       public double getProductprice()
       {
              return price;
       }
       
       
}
class CartItem
{
        private Product product;
        int quantity; 
        public CartItem(Product product,int quantity)
        {
                  this.product = product;
                  this.quantity = quantity;
        }
        public void setProduct(Product product)
       {
              this.product = product;
       }
       public void setQuantity(int quantity)
       {
              this.quantity = quantity;
       }
        public Product getProduct()
       {
              return product;
       }
       public int getQuantity()
       {
              return quantity;
       }
}
class ShoppingCart
{
        List<CartItem> cartlist;
        public ShoppingCart()
        {
                   cartlist = new ArrayList<>();
        }
        public void addItem(Product product,int quantity)
        {
                   CartItem  more = new CartItem(product,quantity);
                   cartlist.add(more);
        }
        public void removeItem(Product product)
        {
                   
                   for(int i = 0 ; i < cartlist.size() ; i++)
                   {
                              CartItem pro =  cartlist.get(i);
                              if(pro.getProduct().equals(product))
                              {
                                      cartlist.remove(i);
                                      break;
                              }
                   }
        }
        public double getprice()
        {
               double price = 0;
               for(CartItem cartitem:cartlist)
               {
                       price += cartitem.getProduct().getProductprice()*cartitem.getQuantity();  
               }
               return price;
        }
}
class OnlineShopping
{
          public static void main(String k[])
          {
                     Product p1 = new Product(1,"AAA",90);
                     Product p2 = new Product(2,"BBB",190);
                     Product p3 = new Product(3,"CCC",290);
                     ShoppingCart sp = new ShoppingCart();
                     sp.addItem(p1,1);
                     sp.addItem(p2,1);
                     sp.addItem(p3,1);
                     System.out.println("Items in the cart:");
                     for(CartItem cartitem : sp.cartlist)
                     {
                             System.out.println("Product: "+cartitem.getProduct().getProductname()+"  Quantity: "+cartitem.getQuantity());
                     }
                     System.out.println("Total: "+sp.getprice());
                     sp.removeItem(p2);
                     for(CartItem cartitem : sp.cartlist)
                     {
                             System.out.println("Product: "+cartitem.getProduct().getProductname()+"  Quantity: "+cartitem.getQuantity());
                     }
          }
}