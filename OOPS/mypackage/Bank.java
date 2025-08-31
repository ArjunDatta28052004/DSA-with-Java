package mypackage;

class Account{
    public String name; // public methods
    protected String email; // protected methods
    private String password; // private methods cant be accessed by other classes also

    // getters and setters --> to access and set private methods
    public void setPassword(String pass){
        this.password = pass;
    }
    public String getPassword() {
        return this.password;
    }
}


public class Bank{
    public static void main(String[] args) {
        Account account1 = new Account();
        account1.name = "Arjun";
        account1.email = "dattaarjun13@gmail.com";
        account1.setPassword("kabakucgqc13r");
        System.out.println(account1.getPassword());
    }

}