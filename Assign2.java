// 1.Develop a program to create "Bank Account" object in java with its properties like  
// bank name,branch, ifsc,account number, address and balance etc.
//  (You can take more properties).
// Address should be another object/class with its own properties like door name,
// flat number,apartment,pincode,city,street, state ,country etc. (You can take more properties).

// Create two new accounts for the customer of your choice and display their values on the console with their properties

// for eg: o/p
// 	Name: customer 1
// 	Bank name: ABC
// 	branch: "XYZ" 

// 	etc         (display all properties)


class BankAccount {
    private String bankName ;
    private String ifsc_Code ;
    private int accountNo ;
    private int balance ;

    public BankAccount(String bankName , String ifsc_Code , int accountNo , int balance) {
        this.bankName = bankName;
        this.ifsc_Code = ifsc_Code;
        this.accountNo = accountNo;
        this.balance = balance;
    }

    public void display(){
        System.out.println("Bank Name :"+bankName + " ," + " IFSC Cod :" + ifsc_Code + " Account No. :" + accountNo);
        System.out.println("Balance :"+ balance);
    }

    class Address{
        private int flat_No ;
        private String appartment ;
        private int pincode ;
        private String city ;
        private String state ;
        private String country ;
        
        public Address(int flat_No , String appartment , int pincode , String city , String state , String country){
            this.flat_No = flat_No ;
            this.appartment = appartment ;
            this.pincode = pincode ;
            this.city = city ;
            this.state = state ;
            this.country = country ;
        }


        public void display_Address(){
            System.out.println("Flat No. :" + flat_No + " Appartment :" + appartment + " pincode :" + pincode + " City :" + city + 
                    " State :" + state + " Country :" + country);
        }

    }

}



public class Assign2{
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("SBI", "a123", 123, 10000);
        BankAccount b2 = new BankAccount("HDFC", "h124", 789, 5000);

        BankAccount.Address a1 = b1.new Address(3, "vinayak height1", 440024, "Nagpur","Maharashtra", "India");
        BankAccount.Address a2 = b2.new Address(1, "vinayak height2", 440009, "Nagpur","Maharashtra", "India");

        b1.display();
        b2.display();
        a1.display_Address();
        a2.display_Address();
    }
}