package Assignment;
import java.util.Scanner;

class Mobile{

    String model ;
    String color ;
    float price ;

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public float getPrice() {
        return price;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void display(){
        System.out.println(model + " : " + price + " : " + color);
    }
}




public class Assignment {
    public static void main(String[] args) {
        
        String model ;
        String color ;
        float price ;

        Scanner sc = new Scanner(System.in);

         System.out.println("enter no. of mobile obj");
        int n = sc.nextInt();
        sc.nextLine();

        Mobile[] objList = new Mobile[n];

       
        
        for(int i= 0 ; i < n ; i++){
            System.out.println("enter model");
            model = sc.nextLine();
            
            System.out.println("enter color");
            color = sc.nextLine();
            
            System.out.println("enter price");
            price = sc.nextFloat();
            sc.nextLine();
            
            Mobile obj = new Mobile();
            obj.setModel(model);
            obj.setColor(color);
            obj.setPrice(price);

            obj.display();

            objList[i] = obj;

        }


        for(int i = 0; i < objList.length - 1; i++) {

            for(int j = 0; j < objList.length - 1 - i; j++) {

                if(objList[j].getPrice() < objList[j + 1].getPrice()) {

                    Mobile temp = objList[j];
                    objList[j] = objList[j + 1];
                    objList[j + 1] = temp;
                 }
             }
         }

         for(Mobile obj : objList){
            obj.display();
         }


            

    }
}
