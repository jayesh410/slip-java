#include<stdio.h>
#include<unistd.h>
int main(){
    pid_t pid=fork();
    if(pid==0){
        printf("child process id : %d\n", getpid());
        printf("hellow world\n");
    }else{
        printf("parent process id : %d\n", getpid());
        printf("Hi\n");
    }
    return 0;
}