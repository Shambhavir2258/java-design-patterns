public class Issue {
    private String priority;
    private String status;

    public Issue(String priority, String status) {
        this.status = status;
        this.priority = priority;

    }

    public String getPriority(){
        return priority; 
    }
    public void setPriority(String priority){
        this.priority = priority;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }

}