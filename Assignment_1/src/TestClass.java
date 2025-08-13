public class TestClass {
    public static void main(String[] args) {
        //Bank account class testing:
        BankAccount acc = new BankAccount("976765", 16987.67);
        System.out.println(acc.getBalance());
        acc.deposit(10000);
        System.out.println(acc.getBalance());
        acc.withdraw(20000.67);
        System.out.println(acc.getBalance());
        acc.withdraw(10000);
        System.out.println(acc.getBalance());

        //Student class testing:
        Student student = new Student("Ethan", "ejl149");
        student.addGrade(84);
        student.addGrade(95);
        student.addGrade(76);
        student.addGrade(89);
        double avg = student.getAverageGrade();
        System.out.println(avg);

        //Library class testing:
        Library lib = new Library();
        Book gatsby = new Book("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565");
        Book frankenstein = new Book("Frankenstein", "Mary Shelly", "0486282112");
        Book goldFinch = new Book("The Goldfinch", "Donna Tartt", "0316055425");
        lib.addBook(gatsby);
        lib.addBook(frankenstein);
        lib.addBook(goldFinch);
        lib.printBooks();
        lib.removeBook("0486282112");
        lib.printBooks();

    }
    
   
    

}
