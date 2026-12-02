#include <stdio.h>
 int main(){
   char str[39];
   gets(str);
   int i;
   int len=0;
   for(i=0;str[i]!='\0';i++){
      str[i]=str[i]+32;
      printf("%c",str[i]);
   }
   
    return 0;
 }