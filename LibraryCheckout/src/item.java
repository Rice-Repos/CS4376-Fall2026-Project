public abstract class item {
    String name;
    String id;
    String reDate;

    // abstract constructor
    item(String n, String i, String r){
        this.name = n;
        this.id = i;
        this.reDate = r;
    }

    // concrete methods
    String getName(){
        return this.name;
    }

    String getID(){
        return this.id;
    }

    String getReturn(){
        return this.reDate;
    }

}

//BOOK
class Book extends item {
    String author;
    String isbn;

    Book(String n, String i, String r, String a, String is){
        super(n, i, r);
        this.author = a;
        this.isbn = is;
    }

    String getAuthor(){
        return author;
    }

    String getIsbn(){
        return isbn;
    }
}

//DVD
class DVD extends item {
    int year;
    int upc;

    DVD(String n, String i, String r, int y, int u){
        super(n, i, r);
        this.year = y;
        this.upc = u;
    }

    int getYear(){
        return year;
    }

    int getUpc(){
        return upc;
    }
}