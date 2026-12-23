public class CustomerExecutive implements CustomerSupportHandler {
    private CustomerSupportHandler customerSupportHandler;
    public CustomerExecutive(CustomerSupportHandler customerSupportHandler){
        this.customerSupportHandler = customerSupportHandler;
    }
    public void handleRequest(Issue issue){
        if(issue.getPriority().equals("level2")){
            // Customer executive code
            System.out.println("Customer executive resolved the issue");
            issue.setStatus("SUCCESS");
        }else{
            issue.setStatus("PENDING");
            customerSupportHandler.handleRequest(issue);
            
        }

    }
}