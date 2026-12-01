package polymorphism;

class Child extends Parent {
    public static void display() {
        System.out.println("Child Static");
    }
    @Override
    public void show() {
        System.out.println("Child Instance");
    }
	public void calculate(int i) {
		// TODO Auto-generated method stub
		
	}
}