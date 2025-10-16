// #include<stdio.h>
// #include<unistd.h>
// #include<sys/wait.h>
// int main(){
//     pid_t pid = fork();
//     if (pid==0){
//         nice(-5);
//         for(int i=0;i<5;i++){
//             printf("child process (high priority ) < %d\n", i);
//             sleep(1);
//         }
//     }else{
//         for(int i=0;i<5;i++){
//             printf("parant process %d\n",i);
//             sleep(1);
//         }
    
//     }
//     return 0;
// }


// #include<stdio.h>
// #include<unistd.h>
// #include<sys/wait.h>

// int main(){
//     pid_t pid = fork();
//     if(pid == 0){
//         nice(-5);
//         for(int i=0;i<5;i++){
//         printf("child process has high priority %d\n",i);
//         sleep(1);
//     }}else{
       
//         for(int i=0;i<5;i++){
//             printf("parent process %d \n", i);
//             sleep(1);
//         }
    
//     }
//     return 0;
// }


// #include<stdio.h>
// #include<unistd.h>
// int main(){
//     pid_t pid = fork();
//     if (pid==0){
//         printf("child process id :: %d\n",getpid());
//         printf("Hello World\n");
//     }else{
//         printf("parent process id :: %d\n",getpid());
//         printf("Hi\n");
//     }
// }

// #include<stdio.h>
// #include<unistd.h>
// #include<sys/wait.h>
// int main(){
//     pid_t pid=fork();
//     if(pid == 0){
//      printf("child id process :: %d\n",getpid());
//      execlp("/bin/ls","ls",NULL);  
//     }
// //     else{
// //         printf("parent proces id :: %d\n",getpid());
// //         wait(NULL);
// //         printf("control is given back to the parent after the child process terminates. ");
// //     }
// //     return 0;
// // }

// #include<stdio.h>
// #include<unistd.h>
// int main(){
//     pid_t pid = fork();
//     if(pid>0){
//         printf("parent pocess id :: %d\n",getpid());
//         sleep(2);
//         printf("parent exiting\n");
//     }else{
//         printf("child process id :: %d\n parent process id :: %d\n",getpid(),getppid());
//         sleep(5);

//     }
//     return 0;
// }

// #include<stdio.h>
// #include<unistd.h>
// int main(){
//     pid_t pid = fork();
//     if(pid == 0 ){
//         nice(-5);
//         for(int i=0;i<5;i++){
//             printf("highest priority os child process %d\n", i);
//             sleep(1);
//         }
//         for(int i=0;i<5;i++){
//             printf("parent process %d\n",i);
//             sleep(1);
//         }
//     }
// }
// 
// #include<stdio.h>
// #include<time.h>
// int main(){
//     clock_t start, end;
//     double cup_t_used;
//     start = clock();
//     for(long i=0;i<100000000;i++);
//     end=clock();
//     cup_t_used = ((double)(end-start))/CLOCKS_PER_SEC;
//     printf("ti is :: %f sec \n",cup_t_used);
// }


// #include<stdio.h>
// #include<unistd.h>
// #include<sys/wait.h>
// int main(){
//     pid_t pid = fork();
//     if(pid ==0){
//         execlp("/bin/ls","ls",NULL);
//     }else{
//         sleep(5);
//         wait(NULL);
//         printf("parent process recumes after child process execution.");
//     }
// }

#include<stdio.h>
int main(){
    int n, r;
    printf("enter a process :: ");
    scanf("%d",&n);
    printf("enter a resourcess :: ");
    scanf("%d",&r);

    int max[n][r], alloc[n][r], need[n][r];

    printf("enter a matrix:\n");
    for(int i=0;i<n;i++){
        for(int j=0;j<r;j++){
            scanf("%d",&max[i][j]);
        }
    }
    printf("enter allocation :\n");
    for(int i=0;i<n;i++){
        for(int j=0;j<r;j++){
            scanf("%d", &alloc[i][j] );
        }
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<r;j++){
            need[i][j]= max[i][j] - alloc[i][j];
        }
    }
    printf("need matrix :: \n");
    for(int i=0;i<n;i++){
        for(int j=0;j<r;j++){
            printf("%d",need[i][j]);
        }
        printf("\n");
    }
    return 0;
}