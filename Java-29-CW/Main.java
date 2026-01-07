class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    // create new dog objects 
      Dog dog1 = new Dog();
      dog1.breed="husky"
      dog1.age=3; 
      dog1.name="tim";
    // make dogs bark (invoke function)
      dog1.bark();
   
    
  }




  
  int randInt(int lower, int upper){
    int range = upper - lower + 1;
    return (int)(Math.random()*range) +lower;
  }

}