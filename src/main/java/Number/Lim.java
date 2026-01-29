package Number;

public class Lim {

    public static void main(String[] args) {
        int n = Integer.MAX_VALUE;
        System.out.println(Math.pow(1 + (double) 1 / n, n));
        System.out.println(Math.E);

        int sum = 0 , i ,j;

        for ( i =3 ; i <= 10000000 ; i+=2){
            for (j = 2 ; j <=Math.sqrt(i)+1; j++){
                if (i%j==0){
                    break;
                }
                if (j>Math.sqrt(i)){
                    sum++;
                }
            }
        }
        System.out.println(sum+1);
    }
}