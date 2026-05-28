package array;

public class SearchElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]={3,6,7,8,0};
	      int target=0;
	      
	     
	      boolean flag=false;
	      
	     for(int num:a){
	         
	         if(num==target){
	             
	             flag=true;
	         }
	     }
	     
	     if(flag){
	         
	         System.out.println("element found");
	     }
	   
	      else{
	          
	          System.out.println("element not found");
	      }
	}

}
