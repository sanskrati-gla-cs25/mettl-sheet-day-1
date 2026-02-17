import java.io.*;
import  java.util.*;
class UserMainCode {
public int secondLastDigitOf(int input1){
int ld=Math.abs((input1/10)%10);
if(input1<=9 && input1>= -9)
        return (-1);
        else 
        return ld;
        
}}