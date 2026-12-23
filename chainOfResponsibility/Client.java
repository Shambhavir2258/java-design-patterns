public class Client {
    private CustomerSupportHandler customerSupportHandler;

    public Client(CustomerSupportHandler customerSupportHandler){
        this.customerSupportHandler = customerSupportHandler;
    }
    public void raiseIssue( Issue issue){
        customerSupportHandler.handleRequest(issue);

    }
}