




    public void executeGradeReport(double score) {

    if (!validateScore(score)) {
        System.out.println("Invalid Score");
        return; e
    }


    char letterGrade = calculateLetterGrade(score);


    displayPerformanceMessage(letterGrade);
}
    

