# Library Management (Java Collections and Files)

Books are stored in a HashMap (by ISBN), members in an ArrayList. Data is saved to `library.txt`.

## Run (Java 17+)
    javac -d out src/library/*.java
    java -cp out library.Main

## Sample session
Menu lines shortened.

    Choice: 1
    ISBN: 101
    Title: Harry Potter
    Author: J.K. Rowling
    Choice: 2
    Name: Asha
    Member id: 1
    Choice: 2
    Name: Ravi
    Member id: 2
    Choice: 3
    Title or author (Enter for all): harry
    101 - Harry Potter by J.K. Rowling [Available]
    Choice: 4
    ISBN: 101
    Member id: 1
    Issue date yyyy-mm-dd (Enter for today): 2026-12-01
    Issued
    Choice: 4
    ISBN: 101
    Member id: 2
    Issue date yyyy-mm-dd (Enter for today):
    Book is already issued
    Choice: 0

    (program restarted)

    Choice: 6
    101 - Harry Potter by J.K. Rowling [Issued 2026-12-01, due 2026-12-15]
    Choice: 5
    ISBN: 101
    Returned
    Choice: 0
