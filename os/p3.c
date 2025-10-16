#include<stdio.h>
#include<unistd.h>
#include<sys/wait.h>
int main(){
    pid_t pid = fork();
    if(pid == 0){
        printf("child process id :: %d\n", getpid());
        execlp("/bin/ls","ls",NULL);
    }else{
        printf("parent process id :: %d\n", getpid());
        wait(NULL);
        printf("Child process finished, control returned to parent.\n");

    }
}

Q.1 Write a program to create a child process using fork().The parent should goto sleep state and child process 
should begin its execution. In the child process, use execl() to execute the “ls” command.

Q.1 Write a program to create a child process using fork().The parent should goto sleep state and
child process should begin its execution. In the child process, use execl() to execute the “ls”
command.

