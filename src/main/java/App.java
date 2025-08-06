import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean.getMessage());

        var helloworld = applicationContext.getBean("helloworld", HelloWorld.class);

        var catBad = applicationContext.getBean("cat", Cat.class);

        var catGood = applicationContext.getBean("cat", Cat.class);

        System.out.println("helloWorld == helloworld " +(helloworld == bean));

        System.out.println("catBad == catGood " + (catBad == catGood));


    }
}