package _03_Workout;

import java.util.ArrayList;
import java.util.List;

public class Workout {
    private List<Exercise> exercises;
    private String type;
    private int exerciseCount;

    public Workout(String type, int exerciseCount) {
        this.type = type;
        this.exerciseCount = exerciseCount;
        this.exercises = new ArrayList<>();
    }
    public void addExercise(Exercise exercise){
        if(this.exercises.size()<this.exerciseCount){
            this.exercises.add(exercise);
            this.exerciseCount++;
        }
    }
    public boolean removeExercise(String name, String muscle){
        for (Exercise exercise:this.exercises) {
            if(exercise.getName().equals(name) && exercise.getMuscle().equals(muscle)){
                this.exercises.remove(exercise);
                return true;
            }
        }
        return false;
    }
    public Exercise getExercise(String name, String muscle) {
        Exercise ex = null;
        for (Exercise exercise:this.exercises) {
            if(exercise.getName().equals(name)&&exercise.getMuscle().equals(muscle)){
                ex = exercise;
            }
        }
        return ex;
    }
    public Exercise getMostBurnedCaloriesExercise() {
        Exercise exercise = null;
        int burned = 0;
        for (Exercise ex : this.exercises) {
            if (ex.getBurnedCalories() > burned) {
                burned = ex.getBurnedCalories();
            }
        }

        for (Exercise ex:this.exercises) {
            if(burned==ex.getBurnedCalories()){
                exercise = ex;
                break;
            }
        }
        return exercise;
    }

    public int getExerciseCount() {
        return this.exercises.size();
    }
    public String getStatistics() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Workout type: %s", this.type));
        sb.append(System.lineSeparator());
        for(Exercise exercise : this.exercises){
            sb.append(exercise);
            sb.append(System.lineSeparator());
        }
        return sb.toString();
    }
}
