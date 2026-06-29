class Test{
	public static void main(String[] args) {
		int num = 10,sum=0,i;
		for(i=1;i<num;i++){
			if(num%i==0){
				sum+=i;
			}
		}
		if(sum==num){
			System.out.println("Is Perfect...");
		}
		else{
			System.out.println("Not Perfect...");	
		}
	}
}