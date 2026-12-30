package CaseStudyDay17.Set3;

public class ReportWorker {

    static int pages = 0;
    public static void main(String[] args) throws InterruptedException {

        Thread report = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(100);
                    pages++;
                }
            } 
            catch (InterruptedException e) {
                System.out.println("report stopped after " + pages + " pages");
            }
        }, "report");

        System.out.println(report.getState());
        report.start();

        Thread.sleep(350);
        System.out.println(report.getState());

        report.interrupt();
        report.join();
        System.out.println(report.getState());
    }
}
