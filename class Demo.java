class Demo {
	int x;
	Demo(){
		x=10;
	}
	Demo(int a){
		x=a;
	}

    
  
    void display() {
        System.out.println("Value:"+ x);
    }
    public static void main(String[] args) {
        Demo d1=new Demo();
	Demo d2=new Demo(50);

     
        d1.display();
        d2.display();
    }
}