public class Databaseproxy implements Database {
    private Database db;
    private String role;

    public Databaseproxy(String role){
        this.role = role;
        this.db = new MysqlDatabase();
    }

    @Override 
    public void delete(){
        if(role.equals("ADMIN")){
           db.delete();
        }
        else{
            System.out.println("Access denied");
        }
        
    }

}