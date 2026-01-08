# Anagram test

A simple Kotlin program that finds anagrams in a word list.

## How it works

1. Reads words from `eventyr.txt`
2. Groups words by their "anagram signature" (sorted characters)
3. Prints groups that contain more than one word

## How to run
You can run directly from IntelliJ IDEA or compile and run from the command line:

```bash

kotlinc src/main/kotlin/Main.kt -include-runtime -d anagram.jar
java -jar anagram.jar
```

## Example output

```
at ta
bar bra
dro ord rod
mor rom
...
```
