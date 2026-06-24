package Problem3;

public class Billing {
    public String name;
    public int balance;
    public String [] cart = new String[5];
    public String item;
    public int price;
    public int [] value = new int [5];
    public int totat_Spent;
    public int c;
    public void createCustomer(String name, int balance){

        this.name = name;
        this.balance = balance;
 
        System.out.println("Customer name: "+ name);
        System.out.println("Balance: "+ balance);
        
    }

    public void addToCart(String item, int price){
         if(balance>= price){

            this.cart[c] = item;
            this.value[c]= price;
            System.out.println(item+" added to cart.");
            totat_Spent+= price;
            balance -= price;
            c++;
    
         }
         else{
            System.out.println("Insufficient balance , cannot buy "+ item);
         }
    }
    public void cartInfo(){
        System.out.println("Customer name: "+ name);
        System.out.println("Balance: "+ (balance));
        System.out.println("cart: ");
        if( c == 0){
        
            System.out.println("Cart is empty");
        }
        else{
            for(int i = 0; i<c ; i++){
                System.out.println((i+1)+". "+ cart[i] );

            }

        }

    }
    public void checkOut(){
        System.out.println("checking out...");
        System.out.println("Items Bought...");
        for(int i = 0; i<c; i++){
            System.out.println((i+1)+ ". "+ cart[i]+ "--"+ " "+ value[i] );
        }
        System.out.println("Total spent: "+ totat_Spent);

        c = 0;
    }
}
