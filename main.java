public void executeGradeReport(double score) {
    // 1. Validation Step
    if (!validateScore(score)) {
        System.out.println("Invalid Score");
        return; // "Stop" execution here
    }

    // 2. Calculation Step (Logic handled by helper)
    char letterGrade = calculateLetterGrade(score);

    // 3. Feedback Step (Output handled by helper)
    displayPerformanceMessage(letterGrade);
}