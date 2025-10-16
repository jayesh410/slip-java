#include<stdio.h>
#include<unistd.h>
int main(){
    pid_t pid = fork();
    if (pid == 0){
       sleep(5);
        printf("chilid process id :: %d, parent id : %d ", getpid(), getppid());
    }else{
        
        printf("parent process id :: %d\n", getpid());
        sleep(2);
        printf("parent exiting ...\n");
    }
    return 0;
}

Write a program that demonstrates the use of nice() system call. After a child 
process is started using fork(), assign higher priority to the child using nice() system call.

Q.1 Write a program that demonstrates the use of nice () system call. After a child process is
started using fork (), assign higher priority to the child using nice () system call.
