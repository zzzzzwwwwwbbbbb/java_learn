package Thread;

public class AduGen extends Thread {
    public static void main(String[] args) throws InterruptedException {
        Thread adugen = new Thread() {
            public void run() {
                int i = 0;
                while (true) {

                        i++;
                        System.out.println("波动拳第"+i+"发");
                        if (i<3){
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                    }else {
                        System.out.println("开始5s的充能");
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        i =0;
                    }
                }
            }
        };
        adugen.start();
    }
}