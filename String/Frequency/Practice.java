

// public class Practice{

// 	public static void main(String[] args) {
// 					String s="Programming language";
// 					int[] arr=new int[127];
// 					int max=0;
// 					char res=' ';
// 					for(char ch:s.toCharArray()) {
						
// 						arr[ch]++;
// 					}
					
// 					for(int i=65;i<122;i++) {
// 						if(arr[i]>max) {
// 							max=arr[i];
// 							res=(char)i;
							
// 						}
// 					}
// 					System.out.println(res+":"+max);
// 				}

// 			}      

             class Practice{
				public static void main(String[] args) {
					String s = "Programming is ";
					String[] s1 = s.split(" ");
					for (String ch : s1) {
						String x = ch;
					
					
					
					char [] strin = x.toCharArray();
					System.out.print(new String(ch)+ " ");
				}
			 }
			}
        
        
    
