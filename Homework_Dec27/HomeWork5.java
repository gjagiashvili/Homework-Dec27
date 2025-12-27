import java.util.ArrayList;
import java.util.List;


class Subscriber {
    String name;

    public Subscriber(String name) {
        this.name = name;
    }

    public void update(String blogName, String article) {
        System.out.println("Hi " + name + " a new article called " + article + " Was posted on blog" + blogName);
    }
}


class Blog {
    String blogName;
    String article;
    List<Subscriber> subscribers = new ArrayList<>(); 

    public Blog(String blogName) {
        this.blogName = blogName;
    }

    public void addSubscriber(Subscriber s) {
        subscribers.add(s);
    }

    public void postArticle(String newArticle) {
        this.article = newArticle;
        notifySubscribers();
    }

    public void notifySubscribers() {
        for (Subscriber sub : subscribers) {
            sub.update(this.blogName, this.article);
        }
    }
}

public class HomeWork5 {
    public static void main(String[] args) {

        Subscriber sub1 = new Subscriber("Davit");
        Subscriber sub2 = new Subscriber("Ana");
        Subscriber sub3 = new Subscriber("Gio");

        Blog foodBlog = new Blog("Cooking Food");
        Blog techBlog = new Blog("How to use your phone");


        techBlog.addSubscriber(sub1);
        techBlog.addSubscriber(sub3);
        
        foodBlog.addSubscriber(sub2);
        foodBlog.addSubscriber(sub3); 

        System.out.println("--- Food Blog Update ---");
        foodBlog.postArticle("How to make ravioli");

        System.out.println("\n--- Phone Blog Update ---");
        techBlog.postArticle("How to take a photo");
    }
}