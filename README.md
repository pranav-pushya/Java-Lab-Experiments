# Java Lab Experiments

Programming in Java (25CSE0202), Semester 3, CSE AIML.

Practice solutions based on the course handout, section 6(b). Review and run each experiment before submission; acknowledge assistance according to course rules.

| Lab periods | Program |
|---|---|
| 1-3 | Lab01_StudentRecords.java |
| 4-6 | Lab02_CreatingThreads.java |
| 7-9 | Lab03_ThreadControl.java |
| 10-12 | Lab04_ThreadStates.java |
| 13-15 | Lab05_RaceCondition.java |
| 16-18 | Lab06_SynchronizedBlock.java |
| 19-21 | Lab07_ProducerConsumer.java |
| 22-24 | Lab08_ThreadPool.java |
| 25-27 | Lab09_CallableFuture.java |
| 28-30 | Lab10_DatabaseConnection.java |
| 31-33 | Lab11_DatabaseOperations.java |
| 34-36 | Lab12_PreparedStatement.java |
| 37-39 | Lab13_StudentCRUD.java |
| 40-42 | Lab14_ResultSetMapping.java |
| 43-46 | Lab15_DatabaseMetadata.java |
| 47-49 | Lab16_Transactions.java |
| 50-51 | Lab17_LambdaExpressions.java |
| 52-55 | Lab18_StreamOperations.java |
| 56-57 | Lab19_StreamCollectors.java |
| 58-60 | Lab20_GenericsAndFiles.java |

## Run

JDK 21 is required. From PowerShell in this folder:

~~~powershell
javac -d bin *.java
java -cp bin Lab01_StudentRecords
~~~

For JDBC (10-16), install MySQL and Connector/J. Create the practice database:

~~~sql
CREATE DATABASE IF NOT EXISTS java_lab;
~~~

~~~powershell
$jar = 'D:/CSE AI ML/Sem 3/JAVA/mysql-connector-j-26.10.0/mysql-connector-j-26.10.0.jar'
$env:LAB_DB_PASSWORD = Read-Host 'MySQL password' -MaskInput
java -cp "bin;$jar" Lab10_DatabaseConnection
~~~

Run Lab10 first to create Student. For Lab11 enter an unused ID, single-word name, course and marks (e.g. 30 Raj CSE 70). Lab13 menu changes persist in the practice database. Lab16 demonstrates both commit and rollback in a temporary table. Thread output order may vary; an unsynchronized count can occasionally equal the expected count.

Lab20 creates sample CSV files in the temporary folder and prints the updated file path.

