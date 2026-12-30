package CaseStudyDay17.Set3;

public class AuditDemo {

    static ThreadLocal<String> CURRENT_USER =new ThreadLocal<>();

    static void audit(String action) {
        System.out.println(Thread.currentThread().getName() +": " + CURRENT_USER.get() +" did " + action);
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            try {
                CURRENT_USER.set("anita");
                audit("login");
            }
             finally {
                CURRENT_USER.remove();
            }

        }, "request-1");


        Thread t2 = new Thread(() -> {

            try {
                CURRENT_USER.set("bharath");
                audit("download");
            } 
            finally {
                CURRENT_USER.remove();
            }
        }, "request-2");


        Thread t3 = new Thread(() -> {

            try {
                CURRENT_USER.set("chitra");
                audit("logout");
            } finally {
                CURRENT_USER.remove();
            }
        }, "request-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("main: " + CURRENT_USER.get());
    }
}
