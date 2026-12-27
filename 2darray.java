import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      int[][] arr = {
    {10, 20, 30},
    {40, 50, 60},
    {70, 80, 90}
};
for(int i=0;i<3;i++){
int sum=0;
  for(int j=0;j<arr[i].length;j++){
    sum+=arr[i][j];
  }
  System.out.println("sum of row "+(i+1) +":"+sum);
}

for(int i=0;i<arr[0].length;i++){
int sumc=0;
  for(int j=0;j<arr.length;j++){
    sumc+=arr[j][i];
  }
  System.out.println("sum of column"+(i+1) +":"+sumc);
}
    }
}
