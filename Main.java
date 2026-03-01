public class Main {

    public static void main(String[] args) {

        CustomerMySQLCRUD mysqlCRUD = new CustomerMySQLCRUD();
        mysqlCRUD.runCRUD();

        CustomerMongoCRUD mongoCRUD = new CustomerMongoCRUD();
        mongoCRUD.runCRUD();
    }
}