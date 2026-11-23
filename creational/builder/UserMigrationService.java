public class UserMigrationService{
    public void userMigration(){
        
        User user = new User.UserBuilder().setName("Shambhavi").setAge(21).setCity("Berlin").build();

        System.out.println("user migrated "+user);

    }
}