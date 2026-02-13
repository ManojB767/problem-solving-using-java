import java.io.*;
import java.util.*;
// Read only region start
class UserMainCode
{
public int isPalindrome (String input1){
// Read only region end
// Write code here...
String dummy="";
String input2= input1.toUpperCase();
for(int i=input1.length()-1; i>=0 i--){
dummy += input2.charAt(i);
}
if(dummy.equals(input2)){
return 2;
}else{ return 1;
}
}
}