package service;

import model.Result;

public class ResultCalculator {

    private double calculateTotal(Result r) {
        return r.getDigitalLogicDesign()
             + r.getIslamicStudy()
             + r.getPrincipleOfManagement()
             + r.getObjectOrientedProgramming()
             + r.getDatabaseSubject()
             + r.getExpositoryWriting()
             + r.getFehmUlQuran();
    }
    public double calculateMid(Result r) {
        double total = calculateTotal(r);
        return (total / 210) * 100;
    }

    public double calculateFinal(Result r) {
        double total = calculateTotal(r);
        return (total / 700) * 100;
    }

    public double calculatePercentage(Result r) {
        if ("mid".equalsIgnoreCase(r.getExamType())) {
            return calculateMid(r);
        }
        return calculateFinal(r);
    }

    public String getGrade(double percent) {
        if (percent >= 80) return "A+";
        else if (percent >= 70) return "A";
        else if (percent >= 60) return "B";
        else if (percent >= 50) return "C";
        else return "Fail";
    }
}