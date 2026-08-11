package LibraryCatalogue;

public class Book implements LibraryItem{

    private String title;
    private String author;
    private int pages;

    // Constructor
    public Book() {
        title = "";
        author = "";
        pages = 0;
    }


    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
        } else {
            this.title = title;
        }
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            this.pages = 0;
            System.out.println("Pages must be above 0.");
        }
    }


    @Override
    public void printAllInfo() {
        System.out.println("----- Book -----");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Label: " + getLabel());
        System.out.println("Shelf Code: " + getShelfCode());

    }

    @Override
    public String getLabel() {
        return title;
    }

    @Override
    public String getShelfCode() {
        return "Book";
    }
}
