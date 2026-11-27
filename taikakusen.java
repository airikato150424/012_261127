import java.util.Scanner;

class taikakusen{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        //1.マス目のサイズNを読み込む
        int N = sc.nextInt();

        //2.N×Nのマス目（2次元配列）を用意して数字を入れる
        int[][]grid =new int[N][N];
        for (int i=0;i<N;i++){
            for(int j=0;j<N;j++){
            grid[i][j]=sc.nextInt();
            }
        }
    
        //3.対角線上の数字を合計する
        int total=0;
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                if(i ==j || i+j ==N-1){
                total += grid[i][j];
                }
            }
        }

        //4.こたえを出力する
        System.out.println(total);
    }
}