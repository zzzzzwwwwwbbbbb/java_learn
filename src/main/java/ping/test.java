package ping;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class test {
    public static void main(String[] args) throws IOException {
        InetAddress inetAddress = InetAddress.getLocalHost();
        String str = inetAddress.getHostAddress();
        System.out.println(str);

        Process process = Runtime.getRuntime().exec("ping "+"192.168.100.43");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line = null;
        StringBuilder stringBuilder = new StringBuilder();
        while ((line = bufferedReader.readLine()) !=null){
            if (line.length()!=0){
                stringBuilder.append(line+"\r\n");
            }
            System.out.println("本次指令返回的消息是：");
            System.out.println(stringBuilder);
        }
    }
}
