#include <stdio.h>
#include <stdlib.h>
#include <time.h>

void removeChar(char*, size_t, char);
void printFileChar(FILE*);
int indexOf(char*, char);
int lengthOf(const char*);
char* subString(const char*, int);
char* getName(char*);
long getFileSize(FILE*);

int main () {
    int _1_KB = 1024;
    int _32_KB = _1_KB * 32;

    //Getting string from input
    printf("Drag and drop: ");
    char filePath[100];
    fgets(filePath, 99, stdin);

    //Remove (") from path if exist
    removeChar(filePath, (sizeof(filePath)), '"');
    removeChar(filePath, (sizeof(filePath)), '\n');

    //Open the file
    FILE *file = fopen(filePath, "r+b");
    if (file == NULL) {
        printf("Error opening the file \n");
        return 1;
    }
    printf("File opened successfully\n");

    printf("Started shredding");
    int startTime = time(NULL);

    long fileSize = getFileSize(file);
    fseek(file, 0, SEEK_SET);
    
    for (long i = 0; i < fileSize; i++) {
        fputc(0, file);
    }

    fclose(file);
    printf("Shredding completed\n");
    printf("Time taken: %ds", (time(NULL) - startTime));
    return 0;
}


//Remove a character from a char array or string
void removeChar(char* __array, size_t __size, char __char_to_remove) {
    int writeIndex = 0;

    for (int readIndex = 0; readIndex < __size; readIndex++) {
        if (__array[readIndex] != __char_to_remove) {
            __array[writeIndex] = __array[readIndex];
            writeIndex++;
        }
    }
}

long getFileSize(FILE *file) {
    long currentPosition = ftell(file);
    fseek(file, 0, SEEK_END);
    long endPosition = ftell(file);
    fseek(file, currentPosition, SEEK_SET);
    return endPosition;
}

void printFileChar(FILE *file) {
    char _c;

    while ((_c = fgetc(file)) != EOF) {
        printf("%c", _c);
    }
}

int indexOf(char* __arr, char c) {
    int lastIndex = -1;
    int i = 0;

    while (__arr[i] != '\0') {
        if (__arr[i] == c) {
            lastIndex = i;
        }

        i++;
    }

    return lastIndex;
}


int lengthOf(const char* __arr) {
    int index = 0;

    while (__arr[index] != '\0')
    {
        index++;
    }

    return index;
}

char* subString(const char* __arr, int from) {
    char* name = NULL;
    int index = 0;

    while (__arr[from] != '\0') {
        if (name == NULL) {
            if ((name = (char*)calloc(lengthOf(__arr), sizeof(char))) == NULL) {
                printf("Memory allocation failed\n");
                break;
            }
        }

        name[index] = __arr[from];
        from++;
        index++;
    }

    return name;
}


char* getName(char* __arr) {
    int lastIndexOfSeperator;
    if ((lastIndexOfSeperator = indexOf(__arr, '\\')) == -1) {
        lastIndexOfSeperator = indexOf(__arr, '/');
    }
    
    if (lastIndexOfSeperator == -1) {
        return NULL;
    }

    char* name = subString(__arr, lastIndexOfSeperator + 1);
    return name;
}