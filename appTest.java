Public class appTest{
  Public static void main(string[]args){
    int a=10;
    int b=20;
    int sum=a+b;
     System.out.println("test java application");
     System.out.println("value of a:"+a);
    System.out.println("value of b:"+b);
     System.out.println("calculated sum:"+sum);

  if(sum==30)
  {
     System.out.println("test passed");
  }
    else{
      throw.RuntimeException('test failed');
  }
  }
}
