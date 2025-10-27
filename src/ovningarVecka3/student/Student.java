package ovningarVecka3.student;
/*
Skapa en klass Student:
Konstruktorn ska ta in namn och årskurs.
Skapa en metod promote som ökar årskursen med 1.
Skapa en metod som skriver ut vilket stadie man går på (Lågstadiet, mellanstadiet osv.)
Skapa ett Student-objekt och låt det gå upp en årskurs i main-metoden.
Skriv ut årskurs och stadie ifrån mainmetoden.
 */

public class Student {
    private String name;
    private int grade;

    //konstruktor
    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    //Metod som ökar årskursen med 1
    public void promote() {
        grade++;

    }

   /* // Metod som returnerar vilket stadie eleven går på
    public String getSchoolStage() {
        if (grade >= 1 && grade <= 3) {
            return "Lågstadiet";
        } else if (grade >= 4 && grade <= 6) {
            return "Mellanstadiet";
        } else if (grade >= 7 && grade <= 9) {
            return "Högstadiet";
        } else if (grade >= 10 && grade <= 12) {
            return "Gymnasiet";
        }
        return "Okänt stadie";
    }*/

    public int getGrade() {
        return grade;
    }

    public String getSchoolStage() {
        if (grade < 1) return "Går ej i skolan ännu";
        if (grade < 4) return "Går i lågstadiet";
        if (grade < 7) return "Går på mellanstadiet";
        if (grade <= 9) return "Går i högstadiet";
        return "Går ej i grundskolan";
    }
}
