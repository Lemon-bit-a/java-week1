public class Book {
    private String title;
    private String author;
    private  double price;
    private boolean borrowed;
    public Book(String title,String author,double price){
        this.title = title;
        this.author = author;
        this.price = price;
        this.borrowed = false;
    }
    public void printInfo(){
        System.out.println("书名:"+title+",作者"+author+",价格"+price+",状态"+borrowed);
    }
    public void borrowBook(){
        if(!borrowed){
            System.out.println("借阅成功！");
            this.borrowed = true;
        }
        else{
            System.out.println("这本书已经被借出去了!");
        }
    }
    public void returnBook(){
        System.out.println("归还成功!");
        this.borrowed = false;
    }
    public static void main(String[] args) {
        Book b = new Book("longzu", "jiangnan", 60);
        b.printInfo();
        b.borrowBook();
        b.borrowBook();
        b.returnBook();
        b.printInfo();
    }
}

